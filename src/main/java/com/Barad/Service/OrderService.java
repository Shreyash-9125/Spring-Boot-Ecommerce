
package com.Barad.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Barad.Module.Order;
import com.Barad.Module.OrderItem;
import com.Barad.Module.Product;
import com.Barad.Module.Dto.OrderItemRequest;
import com.Barad.Module.Dto.OrderItemResponce;
import com.Barad.Module.Dto.OrderRequest;
import com.Barad.Module.Dto.OrderResponce;
import com.Barad.Repo.ProductRepo;
import com.Barad.Repo.orderRepo;

@Service
public class OrderService {

    @Autowired
    ProductRepo pRepo;

    @Autowired
    orderRepo oRepo;

    @Transactional
    public OrderResponce placeOrder(OrderRequest orderReq) {

        Order order = new Order();

        order.setOrderId(
            UUID.randomUUID().toString().substring(0, 8).toUpperCase()
        );

        order.setEmailString(orderReq.email());
        order.setStatu("placed");
        order.setCustemoerName(orderReq.customerName());
        order.setOrderDataDate(LocalDate.now());

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemRequest itemReq : orderReq.items()) {

            Product product = pRepo.findById(itemReq.productId())
                .orElseThrow(() ->
                    new RuntimeException("Product not found")
                );

            if (itemReq.quantity() <= 0) {
                throw new RuntimeException("Invalid quantity");
            }

            if (product.getQuantity() < itemReq.quantity()) {
                throw new RuntimeException("Insufficient stock");
            }

            product.setQuantity(
                product.getQuantity() - itemReq.quantity()
            );

            pRepo.save(product);

            OrderItem orderItem = new OrderItem();

            orderItem.setProduct(product);

            orderItem.setPrice(
                product.getPrice() * itemReq.quantity()
            );

            orderItem.setQuantity(itemReq.quantity());

            orderItem.setOrder(order);

            items.add(orderItem);
        }

        order.setItems(items);

        Order savedOrder = oRepo.save(order);

        List<OrderItemResponce> itemResponces = new ArrayList<>();

        for (OrderItem res : savedOrder.getItems()) {

            OrderItemResponce orderRea =
                new OrderItemResponce(
                    res.getProduct().getName(),
                    res.getQuantity(),
                    res.getPrice()
                );

            itemResponces.add(orderRea);
        }

        OrderResponce orderRespose = new OrderResponce(
            savedOrder.getOrderId(),
            savedOrder.getCustemoerName(),
            savedOrder.getEmailString(),
            savedOrder.getStatu(),
            savedOrder.getOrderDataDate(),
            itemResponces
        );

        return orderRespose;
    }

    public List<OrderResponce> getAllResposes() {

        List<Order> orders = oRepo.findAll();

        List<OrderResponce> orderResponces = new ArrayList<>();

        for (Order order : orders) {

            List<OrderItemResponce> itemResponces =
                new ArrayList<>();

            for (OrderItem item : order.getItems()) {

                OrderItemResponce orderRes =
                    new OrderItemResponce(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getPrice()
                    );

                itemResponces.add(orderRes);
            }

            OrderResponce orderResponce = new OrderResponce(
                order.getOrderId(),
                order.getCustemoerName(),
                order.getEmailString(),
                order.getStatu(),
                order.getOrderDataDate(),
                itemResponces
            );

            orderResponces.add(orderResponce);
        }

        return orderResponces;
    }
}
