package com.jilani.crudoperations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/prod")
public class ProductController {
	
	@Autowired
	private ProductService ps;
	
	
	@PostMapping("/addProduct")
	public ProductEntity addProduct(@RequestBody ProductEntity product) {
		
		return ps.saveProduct(product);
	}
	
	@PostMapping("/addProducts")
	public List<ProductEntity> addProductAll(@RequestBody List<ProductEntity> products){
		
		return ps.saveProducts(products);
	}
	
	//@GetMapping("/getProducts")
	@RequestMapping(value = "/getProducts",produces = "application/json",method = RequestMethod.GET)
	public List<ProductEntity> findAllProducts(){
		return ps.getProducts();
	}
	
	//@GetMapping("/productId/{pid}")
	@RequestMapping(value = "/productId/{pid}",produces = "application/json",method = RequestMethod.GET)
	public ProductEntity findProductById(@PathVariable int pid) {
		return ps.getProductById(pid);
	}
	
	//@GetMapping("/productName/{pname}")
	@RequestMapping(value = "/productName/{pname}",produces = "application/json",method = RequestMethod.GET)
	public ProductEntity findProductByName(@PathVariable String pname) {
		return ps.getProductByName(pname);
	}
	
	@PutMapping("/updateproduct")
	public ProductEntity updateProduct(@RequestBody ProductEntity product) {
		return ps.updateProduct(product);
	}
   
	@DeleteMapping("/delete/{did}")
	public String deleteProduct(@PathVariable int did) {
		return ps.deleteProduct(did);
	}
}
