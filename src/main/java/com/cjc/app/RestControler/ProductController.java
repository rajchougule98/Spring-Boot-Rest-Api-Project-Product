package com.cjc.app.RestControler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.Service.ProductService;
import com.cjc.app.model.Product;

@RestController
public class ProductController {

	@Autowired
	ProductService productservice;
	
	
	
@PostMapping(value="/addProduct",consumes = { "application/xml","application/json"},produces = {"application/xml","application/json"})
 public Product addProduct(@RequestBody Product product) {
	 
	 Product saveProduct=productservice.saveProudct(product);
	 
	 return saveProduct;
 }

//url :-> Get : http://localhost:9011/getProduct/{id}



@GetMapping(value="/getProduct/{id}",produces = {"application/xml","application/json"})
public Product getProduct(@PathVariable int id) {
	
	
	Product getProduct=productservice.getProduct(id);
	return getProduct;
}

//url :-> Delete : http://localhost:9011/deleteProduct/{id}
@DeleteMapping(value="/deleteProduct/{id}")
public void deleteProduct(@PathVariable int id) {
	productservice.deleteProduct(id);
}
//url :-> allProducts : http://localhost:9011/getProducts
@GetMapping(value="/getProducts")
public List<Product> getProducts(){
	List<Product> plist=productservice.getProducts();
return plist;
}
@PutMapping(value="/updateProduct/{id}",produces = "application/xml")
public Product updateProduct(@PathVariable int id,  @RequestBody Product product) {
	
	System.out.println("Controllor");
	Product updateproduct=productservice.updateProduct(id,product);
	
	return updateproduct;
	
}
@PutMapping(value="/upProduct/{id}")
public Product upProduct(@PathVariable int id,@RequestBody Product product) {
	
	Product updateProduct = productservice.updateProduct(id, product);
	
	return updateProduct;
}
}
