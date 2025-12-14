package com.Spring.Ecom1.Model.Dto;

import java.math.BigDecimal;

public record OrderItemResponse (String productName,
                                 int quantity,
                                 BigDecimal totalPrice){
}
