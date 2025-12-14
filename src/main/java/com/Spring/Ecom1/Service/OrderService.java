package com.Spring.Ecom1.Service;

import com.Spring.Ecom1.Model.Dto.OrderItemRequest;
import com.Spring.Ecom1.Model.Dto.OrderItemResponse;
import com.Spring.Ecom1.Model.Dto.OrderRequest;
import com.Spring.Ecom1.Model.Dto.OrderResponse;
import com.Spring.Ecom1.Model.Order;
import com.Spring.Ecom1.Model.OrderItem;
import com.Spring.Ecom1.Model.Product;
import com.Spring.Ecom1.Repo.OrderRepo;
import com.Spring.Ecom1.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;

    public OrderResponse placeOrder(OrderRequest request) {
        Order order = new Order();
        String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(request.customerName());
        order.setEmail(request.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
       List<OrderItem> items=new ArrayList<>();
       for(OrderItemRequest req :request.items()){
         Product repo= productRepo.findById(req.productId()).orElseThrow(()->new RuntimeException("Product not found"));
         repo.setStockQuantity(repo.getStockQuantity() - req.quantity());
         OrderItem item=new OrderItem(repo, req.quantity(), repo.getPrice().multiply(BigDecimal.valueOf(req.quantity())),order);
         items.add(item);

        }
       order.setOrderItems(items);
        Order savedOrder = orderRepo.save(order);
       List<OrderItemResponse> responses=new ArrayList<>();
       for(OrderItem item:order.getOrderItems()){
           OrderItemResponse response=new OrderItemResponse(item.getProduct().getName(),
                   item.getQuantity(),
                   item.getTotalPrice());
           responses.add(response);

       }
        OrderResponse orderResponse = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                responses
        );
       return orderResponse;

    }

    public List<OrderResponse> getAllOrderResponses() {


        List<Order> orders = orderRepo.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();

        for (Order order : orders) {


            List<OrderItemResponse> itemResponses = new ArrayList<>();

            for(OrderItem item : order.getOrderItems()) {
                OrderItemResponse orderItemResponse = new OrderItemResponse(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getTotalPrice()
                );
                itemResponses.add(orderItemResponse);

            }
            OrderResponse orderResponse = new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getEmail(),
                    order.getStatus(),
                    order.getOrderDate(),
                    itemResponses
            );
            orderResponses.add(orderResponse);
        }

        return orderResponses;



    }
}
