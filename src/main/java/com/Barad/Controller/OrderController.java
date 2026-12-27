package com.Barad.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Barad.Module.Dto.OrderRequest;
import com.Barad.Module.Dto.OrderResponce;
import com.Barad.Service.OrderService;

@RestController
public class OrderController {

	@Autowired
	OrderService service;

	@PostMapping("/orders/place")
	public ResponseEntity<OrderResponce> placeOrder(@RequestBody OrderRequest orderReq ){
		
		OrderResponce  responce = service.placeOrder(orderReq);
		
		return new ResponseEntity<>(responce,HttpStatus.ACCEPTED);
	}
	
	
	@GetMapping("orders")
	public ResponseEntity<List<OrderResponce> > getAllData(){
		
		List<OrderResponce> orderRespoce = service.getAllResposes();
		
		return new ResponseEntity<>(orderRespoce,HttpStatus.ACCEPTED);
	}

}
