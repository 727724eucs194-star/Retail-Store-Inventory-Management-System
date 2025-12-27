package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import java.util.List;

public interface ProductService {

    Product createProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long id);

    Product updateProduct(Long id, Product product);

    boolean deleteProduct(Long id);

    List<Product> getProductsByCategoryName(String categoryName);

    Product getProductByName(String name);
}
