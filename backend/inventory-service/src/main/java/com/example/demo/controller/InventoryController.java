package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LowStockItem;
import com.example.demo.entity.Stock;
import com.example.demo.service.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Stock add(@RequestParam String sku, @RequestParam int qty) {
        return service.addStock(sku, qty);
    }

    @PostMapping("/reserve")
    public void reserve(@RequestParam String sku, @RequestParam int qty) {
        service.reserve(sku, qty);
    }
    
    @GetMapping("/low-stock")
    public List<LowStockItem> lowStock() {
        return service.getLowStock();
    }
}

