package com.Barad.Module.Dto;

public record OrderItemResponce(
    String productName,
    int quantity,
    int totalPrice
) {

}