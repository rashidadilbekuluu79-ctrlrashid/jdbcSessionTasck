package org.example.dao.daoImpl;

import org.example.config.JdbcConfig;
import org.example.dao.OrderDao;
import org.example.emums.Status;
import org.example.model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {
    private final Connection connection = JdbcConfig.getConnection();
    @Override
    public void createTableOrders() {
        String sql = "CREATE TABLE orders(" +
                "id serial PRIMARY KEY ," +
                "order_name VARCHAR(40) NOT NULL ," +
                "amount INT ," +
                "status VARCHAR(40) NOT NULL )";
        try (Statement statement = connection.createStatement()){
            statement.executeUpdate(sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String insertOrder(Order order) {
        String sql = "INSERT INTO orders(order_name,amount,status) VALUES (?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1,order.getOrderName());
            preparedStatement.setInt(2,order.getAmount());
            preparedStatement.setString(3,order.getStatus().name());
            preparedStatement.executeUpdate();
            return "Успешно добавлено";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Order findOrderById(Long id) {
        String sql = "SELECT * FROM orders WHERE id=?";
        Order order = null;
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setLong(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                order = new Order();
                order.setId(resultSet.getLong("id"));
                order.setOrderName(resultSet.getString("order_name"));
                order.setAmount(resultSet.getInt("amount"));
                String status = resultSet.getString("status");
                order.setStatus(Status.valueOf(status));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return order;
    }

    @Override
    public String updateOrder(Long id, Order order) {
        String sql = "UPDATE orders SET order_name=?, amount=?, status=? WHERE id=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1,order.getOrderName());
            preparedStatement.setInt(2,order.getAmount());
            preparedStatement.setString(3,order.getStatus().name());
            preparedStatement.setLong(4,id);
            preparedStatement.executeUpdate();
            return "Успешно обновлено";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String deleteOrder(Long id) {
        String sql = "DELETE FROM orders WHERE id=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setLong(1,id);
            preparedStatement.executeUpdate();
            return "Успешно удалено";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Order> findAllOrders() {
        String sql = "SELECT * FROM orders";
        List<Order> orders = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Order order = new Order();
                order.setId(resultSet.getLong("id"));
                order.setOrderName(resultSet.getString("order_name"));
                order.setAmount(resultSet.getInt("amount"));
                String status = resultSet.getString("status");
                order.setStatus(Status.valueOf(status));
                orders.add(order);
            }
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
        return orders;
    }

    @Override
    public List<Order> findOrdersByStatus(String status) {
        String sql = "SELECT * FROM orders WHERE status=?";
        List<Order> orders = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1,status);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Order order = new Order();
                order.setId(resultSet.getLong("id"));
                order.setOrderName(resultSet.getString("order_name"));
                order.setAmount(resultSet.getInt("amount"));
                String status1 = resultSet.getString("status");
                order.setStatus(Status.valueOf(status1));
                orders.add(order);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return orders;
    }
}
