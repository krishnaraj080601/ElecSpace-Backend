package com.Spring.Ecom1.Model.Dto;

import java.util.List;

public record OrderRequest(String customerName,
                           String email,
                           List<OrderItemRequest> items) {
}
