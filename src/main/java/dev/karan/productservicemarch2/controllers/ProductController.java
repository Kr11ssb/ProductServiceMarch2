package dev.karan.productservicemarch2.controllers;

import dev.karan.productservicemarch2.dtos.CreateProductRequestDTO;
import dev.karan.productservicemarch2.models.Product;
import dev.karan.productservicemarch2.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    public ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public Product getSingleProduct(@PathVariable("id") long id) {
        return productService.getSingleProduct(1);
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return null;
    }

    @PostMapping("/products")
    public Product createProduct(@RequestBody CreateProductRequestDTO createProductRequestDTO) {
        return productService.createProduct(createProductRequestDTO);
    }
}
