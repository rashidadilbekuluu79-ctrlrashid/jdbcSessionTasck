package org.example.dao;

import org.example.model.Order;

import java.util.List;

public interface OrderDao {
    void createTableOrders();
    String insertOrder(Order order);
    Order findOrderById(Long id);
    String updateOrder(Long id, Order order);
    String deleteOrder(Long id);
    List<Order> findAllOrders();
    List<Order> findOrdersByStatus(String status);
}
