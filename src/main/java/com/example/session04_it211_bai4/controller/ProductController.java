package com.example.session04_it211_bai4.controller;

import com.example.session04_it211_bai4.model.Product;
import com.example.session04_it211_bai4.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProductData) {

        Product result = productService.updateProductPlainJava(productId, updatedProductData);

        if (result != null) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Không tìm thấy sản phẩm  " + productId);
        }
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {
        boolean isDeleted = productService.deleteProduct(productId);
        if (isDeleted) {
            return ResponseEntity.ok("Xóa thành công sản phẩm : " + productId);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Không tồn tại sản phẩm " + productId);
        }
    }
}