package com.Spring.Ecom1.Controller;

import com.Spring.Ecom1.Model.Dto.OrderRequest;
import com.Spring.Ecom1.Model.Dto.OrderResponse;
import com.Spring.Ecom1.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin

public class OrderController {
    @Autowired
    public OrderService orderservice;
    @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
        OrderResponse response1= orderservice.placeOrder(request);
        return new ResponseEntity<OrderResponse>(response1, HttpStatus.CREATED);

    }
    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> orderResponseList = orderservice.getAllOrderResponses();
        return new ResponseEntity<>(orderResponseList, HttpStatus.OK);
    }
}
