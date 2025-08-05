package com.cjc.app.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.Repository.ProductRepository;
import com.cjc.app.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductRepository productrepository;
	
	
	@Override
	public Product saveProudct(Product product) {
		
		Product saveproduct = productrepository.save(product);
		return saveproduct;
	}


	@Override
	public Product getProduct(int id) {
		Optional<Product> optional = productrepository.findById(id);
		
		if(optional.isPresent()) {
			Product product = optional.get();
		System.out.println(product);
		return product;
		}
		else 
			System.out.println("data Not Found");
		
		return null;
	}


	@Override
	public void deleteProduct(int id) {
	
		productrepository.deleteById(id);
		System.out.println("Delete Done...!");
		
	}


	@Override
	public List<Product> getProducts() {
		List<Product> list = productrepository.findAll();
		return list;
	}


	@Override
	public Product updateProduct(int id, Product product) {
		
		
		
		
		boolean flag = productrepository.existsById(id);
		if(flag) {
			product.setPid(id);
			Product updateproduct = productrepository.save(product);
			return updateproduct;
		}
		else
			System.out.println("Not Save Id not Present");
		
		
		return null;
	}


	@Override
	public Product upProduct(int id, Product product) {
		boolean flag = productrepository.existsById(id);
		if(flag) {
			product.setPid(id);
			Product save = productrepository.save(product);
			return save;
		}
		return null;
	}

}
