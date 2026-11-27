package com.example.scalys.dtos;

import com.example.scalys.models.OrderDetail;
import java.math.BigDecimal;

public record OrderDetailResponse(Long productId, String productName, int quantity,
                                  BigDecimal unitPrice, BigDecimal subtotal,
                                  BigDecimal discountAmount, BigDecimal totalPrice) {
    public static OrderDetailResponse from(OrderDetail detail) {
        return new OrderDetailResponse(detail.getProduct().getId(), detail.getProduct().getName(),
                detail.getQuantity(), detail.getUnitPrice(), detail.getSubtotal(),
                detail.getDiscountAmount(), detail.getTotalPrice());
    }
}
