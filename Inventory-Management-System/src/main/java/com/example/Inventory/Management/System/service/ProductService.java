package com.example.Inventory.Management.System.service;

import com.example.Inventory.Management.System.exception.ResourceNotFoundException;
import com.example.Inventory.Management.System.model.Product;
import com.example.Inventory.Management.System.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService
{
    @Autowired
    ProductRepository repository;

    //find all Products
    public List<Product> findAllProduct() {
        return repository.findAll();
    }

    //find Product by ID
    public Product findProductById(long id) {
       return repository.findById(id)
               .orElseThrow(()-> new ResourceNotFoundException("Product not fond with id : "+id));
    }

    //Add a Product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    //delete product by ID
    public void deleteProductById(long id) {
        repository.deleteById(id);
    }

    //Update Product Quantity
    public Product updateProduct(long id, int quantity) {
        Product existingProduct = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id : "+id));
        existingProduct.setQuantity(quantity);

        return repository.save(existingProduct);
    }
}
