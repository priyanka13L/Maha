package com.example.Rest_Template_order.controller;

import com.example.Rest_Template_order.entity.Order;
import com.example.Rest_Template_order.entity.OrderResponse;
import com.example.Rest_Template_order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;
@PostMapping()
public ResponseEntity<Order> placeOrder(@RequestHeader("X-Authenticated-User") @RequestBody Order order){
    Order order1= orderService.placeOrder(order).getOrder();
    return new ResponseEntity<>(order, HttpStatus.OK);
}


@GetMapping("/{id}")
public ResponseEntity<OrderResponse> getOrderDetails(@RequestHeader("X-Authenticated-User") @RequestParam Long id){
      OrderResponse order=orderService.getOrderDetails(id);
      return new ResponseEntity<>(order,HttpStatus.OK);
}
}
