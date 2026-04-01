package service;

import model.Product;
import exception.InvalidDataException;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private List<Product> list = new ArrayList<>();

    public void add(Product p) throws InvalidDataException {
        if (p.getPrice() <= 0) {
            throw new InvalidDataException("Giá phải > 0");
        }
        list.add(p);
    }

    public void delete(int id) throws InvalidDataException {
        Product found = null;

        for (Product p : list) {
            if (p.getId() == id) {
                found = p;
                break;
            }
        }

        if (found == null) {
            throw new InvalidDataException("Không tìm thấy sản phẩm!");
        }

        list.remove(found);
    }

    public List<Product> getAll() {
        return list;
    }

    public Product findById(int id) {
        for (Product p : list) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void display() {
        list.forEach(System.out::println);
    }
}