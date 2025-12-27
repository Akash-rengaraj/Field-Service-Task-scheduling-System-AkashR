package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrderItem;
import java.util.List;

public interface PurchaseOrderItemService {
    PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem purchaseOrderItem);

    List<PurchaseOrderItem> findPurchaseOrderItemsByOrderId(Long purchaseOrderId);
}
