package com.example.session04_it211_bai4.service;
import com.example.session04_it211_bai4.model.Product;
import com.example.session04_it211_bai4.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Hàm phục vụ cho Controller cách dễ
    public Product updateProductPlainJava(String productId, Product newData) {
        Optional<Product> productOptional = productRepository.findById(productId);
        if (productOptional.isPresent()) {
            return productRepository.update(productOptional.get(), newData);
        }
        return null;
    }

    // Hàm xóa sản phẩm
    public boolean deleteProduct(String productId) {
        return productRepository.deleteById(productId);
    }

}