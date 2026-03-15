package com.example.ecom_project.Service;

import com.example.ecom_project.Model.Product;
import com.example.ecom_project.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private ProductRepository repo;

    @Autowired
    public ProductService(ProductRepository repo){
        this.repo=repo;
    }
    public List<Product> getAllProducts(){
        return repo.findAll();
    }
    public Product getProductById(int id){
        return repo.findById(id).orElse(null);
    }
}
