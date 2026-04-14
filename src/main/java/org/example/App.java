package org.example;

import org.example.emums.Status;
import org.example.model.Order;
import org.example.service.OrderService;
import org.example.service.ServiceImpl.OrderServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        OrderService orderService = new OrderServiceImpl();

//        orderService.createTableOrders();
//        System.out.println(orderService.insertOrder(new Order("телефон", 1, Status.ON_THE_WAY)));
//        System.out.println(orderService.findOrderById(1L));
//        System.out.println(orderService.updateOrder(2L, new Order("Планшед", 4, Status.IN_EXPECTATIONS)));
//        System.out.println(orderService.deleteOrder(1L));
//        System.out.println(orderService.findAllOrders());
//        System.out.println(orderService.findOrdersByStatus(String.valueOf(Status.IN_EXPECTATIONS)));


    }
}
