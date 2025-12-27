package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrder;
import java.util.List;
import java.util.Optional;

public interface PurchaseOrderService {
    PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder);

    List<PurchaseOrder> findAllPurchaseOrders();

    Optional<PurchaseOrder> findPurchaseOrderById(Long id);

    PurchaseOrder updatePurchaseOrder(PurchaseOrder purchaseOrder);
}
