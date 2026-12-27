package com.Barad.Module.Dto;

import java.time.LocalDate;
import java.util.List;

public record OrderResponce(
		
		String orderId,
		String customerName,
		String email,
		String status,
		LocalDate orderDate,
		List<OrderItemResponce> item) {

	
}
