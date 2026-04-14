package org.example.service.ServiceImpl;

import org.example.dao.OrderDao;
import org.example.dao.daoImpl.OrderDaoImpl;
import org.example.model.Order;
import org.example.service.OrderService;

import java.util.List;

public class OrderServiceImpl implements OrderService {
    private final OrderDao orderDao = new OrderDaoImpl();
    @Override
    public void createTableOrders() {
        orderDao.createTableOrders();
    }

    @Override
    public String insertOrder(Order order) {
        return orderDao.insertOrder(order);
    }

    @Override
    public Order findOrderById(Long id) {
        return orderDao.findOrderById(id);
    }

    @Override
    public String updateOrder(Long id, Order order) {
        return orderDao.updateOrder(id, order);
    }

    @Override
    public String deleteOrder(Long id) {
        return orderDao.deleteOrder(id);
    }

    @Override
    public List<Order> findAllOrders() {
        return orderDao.findAllOrders();
    }

    @Override
    public List<Order> findOrdersByStatus(String status) {
        return orderDao.findOrdersByStatus(status);
    }
}
