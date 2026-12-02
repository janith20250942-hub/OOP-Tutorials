package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;


@RestController

public class ProductController {


        @Autowired
        private ProductService productservice;

        @GetMapping("/products")
        public List<Product> getProducts(){
            return productservice.getAllProducts();
        }

        @GetMapping("/products/{id}")
        public Product getProductid(@PathVariable Long id){
                return productservice.getProductById(id).orElse(null);
        }

        @PostMapping("/products")
        public Product addProduct(@RequestBody Product product) {
                return productservice.addProduct(product);
        }

        @DeleteMapping("/products/{id}")
        public void deleteProdcuts(@PathVariable Long id){
                productservice.deleteProduct(id);


        }









}
