package com.example.session04_it211_bai4.repository;

import com.example.session04_it211_bai4.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private final List<Product> productList = new ArrayList<>();
    public ProductRepository() {
        productList.add(new Product("P01", "IPhone 15", 50, 999.0));
        productList.add(new Product("P02", "MacBook M3", 20, 1999.0));
        productList.add(new Product("P03", "AirPods Pro", 100, 249.0));
    }

    // 1. Hàm tìm kiếm sản phẩm theo ID (Dùng Optional để tránh lỗi NullPointerException)
    public Optional<Product> findById(String productId) {
        return productList.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();
    }

    // 2. Hàm lưu dữ liệu cập nhật
    public Product update(Product existingProduct, Product newData) {
        existingProduct.setProductName(newData.getProductName());
        existingProduct.setQuantity(newData.getQuantity());
        existingProduct.setPrice(newData.getPrice());
        return existingProduct;
    }

    public boolean deleteById(String productId) {
        return productList.removeIf(p -> p.getProductId().equalsIgnoreCase(productId));
    }
}