package com.kanha.springboot.crud.example2.service;

import com.kanha.springboot.crud.example2.entity.Product;
import com.kanha.springboot.crud.example2.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;


    public Product saveProduct(Product product) {
        return productRepo.save(product);

    }

    public List<Product> saveProducts(List<Product> products) {
        return productRepo.saveAll(products);
    }

    public List<Product> getProducts() {
        return productRepo.findAll();
    }

    public Product getProductById(int id) {
        return productRepo.findById(id).orElse(null);
    }

    public Object getProductByName(String name) {
        return productRepo.findByName(name);
    }

    public String deletById(int id){
        productRepo.deleteById(id);
        return "Deleted sucsessfully" +id;
    }

    public Product updateProduct(Product product){
        Product existingProduct=productRepo.findById(product.getId()).orElse(null);
        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantiy(product.getQuantiy());
        return productRepo.save(existingProduct);
    }

}
