package com.example.Rest_Template_order.service;

import com.example.Rest_Template_order.entity.Order;
import com.example.Rest_Template_order.entity.OrderResponse;
import com.example.Rest_Template_order.entity.ProductDto;
import com.example.Rest_Template_order.entity.UserDto;
import com.example.Rest_Template_order.repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private RestTemplate restTemplate;

    private final String USER_SERVICE_URL="http://localhost:8081/auth/";
    private final String PRODUCT_SERVICE_URL="http://localhost:8083/product/";

public OrderResponse getOrderDetails(Long orderId){
    Order order=orderRepo.findById(orderId).orElseThrow(()->new RuntimeException("Order not found"));
    UserDto user=restTemplate.getForObject(USER_SERVICE_URL +order.getUserId(),UserDto.class);
    ProductDto product=restTemplate.getForObject(PRODUCT_SERVICE_URL +order.getProductId(),ProductDto.class);
    return new OrderResponse(order,product,user);
}


    public OrderResponse placeOrder(Order order){
      UserDto user=restTemplate.getForObject(USER_SERVICE_URL +order.getUserId(),UserDto.class);
      ProductDto product=restTemplate.getForObject(PRODUCT_SERVICE_URL+order.getProductId(),ProductDto.class);

        Order order1 = new Order();
        order1.setUserId(order.getUserId());
        order1.setProductId(order.getProductId());
        order1.setQuantity(order.getQuantity());
        Order savedOrder = orderRepo.save(order1);
        return new OrderResponse(savedOrder,product,user);
    }


}
