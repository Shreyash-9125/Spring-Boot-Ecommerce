package com.Barad.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Barad.Module.Order;
import com.Barad.Module.Product;

@Repository
public interface orderRepo extends JpaRepository<Order, Long>{
	 Optional<Order> findByOrderId(String orderId);
}

