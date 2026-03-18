package com.dipen.inventoryservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @GetMapping("/{id}")
    public String checkInventory(@PathVariable String id) {

        double random = Math.random();

        // 30% FAILURE
        if (random < 0.3) {
            System.out.println("❌ Inventory FAILED");
            throw new RuntimeException("Inventory failure");
        }

        // 30% SLOW RESPONSE
        if (random < 0.6) {
            try {
                System.out.println("🐢 Inventory SLOW (sleeping 4s)");
                Thread.sleep(4000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("✅ Inventory SUCCESS");
        return "In Stock";
    }
}

