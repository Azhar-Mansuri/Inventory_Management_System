package com.example.Inventory.Management.System.controller;

import com.example.Inventory.Management.System.DTO.UpdateQuantityRequest;
import com.example.Inventory.Management.System.model.Product;
import com.example.Inventory.Management.System.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Inventory")
public class ProductController
{
    @Autowired
    ProductService service;

    //Find All Products
    @GetMapping("/products")
    public List<Product> getALlProducts()
    {
       return service.findAllProduct();
    }

    //Find Product By ID
    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable long id)
    {
        return service.findProductById(id);
    }

    //Add New Product
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product)
    {
        return service.addProduct(product);
    }

    //Update Product By ID
    @PutMapping("/products/{id}")
    public Product updateProduct(@RequestBody UpdateQuantityRequest request, @PathVariable long id) {
        return service.updateProduct(id, request.getQuantity());
    }

    //Delete Product By ID
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id)
    {
        service.deleteProductById(id);
    }
}
