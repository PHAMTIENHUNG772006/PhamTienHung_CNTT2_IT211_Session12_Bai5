package com.re.session12_bai1.service;

import com.re.session12_bai1.model.entity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private long currentId = 1;

    public ProductService() {
        products.add(new Product(currentId++, "Laptop Dell", 1500.0, 10));
        products.add(new Product(currentId++, "iPhone 15", 1000.0, 5));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với ID: " + id));
    }

    public Product addProduct(Product product) {
        product.setId(currentId++);
        products.add(product);
        return product;
    }

    public boolean deleteProduct(Long id) {
        Product product = getProductById(id);
        return products.remove(product);
    }
}