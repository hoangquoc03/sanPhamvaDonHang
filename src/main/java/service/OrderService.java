package service;

import model.Order;
import model.Product;
import exception.InvalidDataException;

import java.util.HashMap;
import java.util.Map;

public class OrderService {

    private Map<String, Order> orders = new HashMap<>();

    public void createOrder(String id) {
        orders.put(id, new Order(id));
    }

    public void addProductToOrder(String orderId, Product p) throws InvalidDataException {
        Order o = orders.get(orderId);

        if (o == null) {
            throw new InvalidDataException("Đơn hàng không tồn tại!");
        }

        o.addProduct(p);
    }

    public void displayOrders() {
        for (Order o : orders.values()) {
            System.out.println(o);
        }
    }

    public void viewOrderDetail(String orderId) throws InvalidDataException {
        Order o = orders.get(orderId);

        if (o == null) {
            throw new InvalidDataException("Không tìm thấy đơn hàng!");
        }

        System.out.println("Chi tiết đơn " + orderId);
        for (Product p : o.getProducts()) {
            System.out.println(p);
        }
        System.out.println("Tổng: " + o.getTotal());
    }
}