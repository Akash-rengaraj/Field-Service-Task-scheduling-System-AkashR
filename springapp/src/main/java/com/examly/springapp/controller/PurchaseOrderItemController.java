package com.examly.springapp.controller;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemService purchaseOrderItemService;

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(@RequestBody PurchaseOrderItem purchaseOrderItem) {
        PurchaseOrderItem saved = purchaseOrderItemService.addPurchaseOrderItem(purchaseOrderItem);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/order/{id}")
    public ResponseEntity<List<PurchaseOrderItem>> getItemsByOrderId(@PathVariable Long id) {
        List<PurchaseOrderItem> items = purchaseOrderItemService.findPurchaseOrderItemsByOrderId(id);
        return new ResponseEntity<>(items, HttpStatus.OK);
    }
}
