package com.example.Rest_Template_order.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


public class OrderResponse {
    private Order order;
    private ProductDto productDto;
    private UserDto userDto;

    public OrderResponse(Order order, ProductDto productDto, UserDto userDto) {
        this.order = order;
        this.productDto = productDto;
        this.userDto = userDto;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public ProductDto getProductDto() {
        return productDto;
    }

    public void setProductDto(ProductDto productDto) {
        this.productDto = productDto;
    }

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDto(UserDto userDto) {
        this.userDto = userDto;
    }
}
