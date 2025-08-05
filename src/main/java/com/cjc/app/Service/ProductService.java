package com.cjc.app.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cjc.app.model.Product;

@Service
public interface ProductService {

	Product saveProudct(Product product);

	Product getProduct(int id);

	void deleteProduct(int id);

	List<Product> getProducts();

	Product updateProduct(int id, Product product);

	Product upProduct(int id, Product product);

}
