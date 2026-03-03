package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.LowStockItem;
import com.example.demo.entity.Stock;
import com.example.demo.repository.StockRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class InventoryService {

    private final StockRepository repo;
    private final RestTemplate restTemplate;

    public InventoryService(StockRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public void reserve(String sku, int qty) {
        int updated = repo.reserve(sku, qty);
        if (updated == 0) {
            throw new RuntimeException("Insufficient stock");
        }
    }

    public Stock addStock(String sku, int qty) {
        Stock stock = repo.findBySku(sku)
                .orElse(new Stock());
        stock.setSku(sku);
        stock.setQuantity(stock.getQuantity() == null ? qty : stock.getQuantity() + qty);
        return repo.save(stock);
    }
    
    public ProductResponse getProduct(String id) {
        String url = "http://localhost:8080/api/products/{id}";
        return restTemplate.getForObject(url, ProductResponse.class, id);
    }
    
    public List<LowStockItem> getLowStock() {
        List<Stock> allStock = repo.findAll();
        List<LowStockItem> result = new ArrayList<>();

        for (Stock s : allStock) {
            ProductResponse product = getProduct(s.getSku());
            int reorderLevel = (product != null && product.getReorderLevel() != null)
                    ? product.getReorderLevel()
                    : 0;
            System.out.println(s.getSku());
            if (s.getQuantity() != null && s.getQuantity() < reorderLevel) {
                result.add(new LowStockItem(s.getSku(), s.getQuantity(), reorderLevel));
            }
        }
        return result;
    }
    
    public static class ProductResponse {
        private Integer reorderLevel;

        public Integer getReorderLevel() { return reorderLevel; }
        public void setReorderLevel(Integer reorderLevel) { this.reorderLevel = reorderLevel; }
    }
}
