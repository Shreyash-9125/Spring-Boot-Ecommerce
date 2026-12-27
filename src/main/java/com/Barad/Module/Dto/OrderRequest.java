
package com.Barad.Module.Dto;

import java.util.List;


public record OrderRequest(
		
		String email,
		String customerName,
		List<OrderItemRequest> items)
	
{
	
	
	

}
