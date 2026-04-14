package org.example.service;

import org.example.model.Order;

import java.util.List;

public interface OrderService {
    void createTableOrders();
    String insertOrder(Order order);
    Order findOrderById(Long id);
    String updateOrder(Long id, Order order);
    String deleteOrder(Long id);
    List<Order> findAllOrders();
    List<Order> findOrdersByStatus(String status);
}
