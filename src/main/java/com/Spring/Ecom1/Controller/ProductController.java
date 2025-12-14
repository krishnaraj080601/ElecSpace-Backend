package com.Spring.Ecom1.Controller;

import com.Spring.Ecom1.Model.Product;
import com.Spring.Ecom1.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {
    @Autowired
    private ProductService productservice;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {
        return new ResponseEntity<>(productservice.getAllProducts(), HttpStatus.ACCEPTED);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = productservice.getProductbyid(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(product, HttpStatus.ACCEPTED);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct( @RequestPart("product") Product product,@RequestPart(value = "imageFile", required = false)MultipartFile image ) throws IOException {
        Product savedProduct = null;
        try {
            savedProduct = productservice.addOrUpdateProduct(product, image);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable int productId) {
        Product product = productservice.getProductbyid(productId);
        if (product.getId() > 0) {
            return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }


    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> UpdateProduct(@PathVariable int id,
                                                @RequestPart("product") Product product,
                                                @RequestPart(value = "imageFile", required = false)MultipartFile image)throws IOException {
        Product updateproduct = null;
        try {
            updateproduct = productservice.addOrUpdateProduct(product, image);
            return new ResponseEntity<>("Product updated successfully", HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product = productservice.getProductbyid(id);
        if (product != null) {
            productservice.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Not Found", HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
        List<Product>product=productservice.getlistofproducts(keyword);
        System.out.println("Search with"+keyword);
        return new ResponseEntity<>(product,HttpStatus.ACCEPTED);
    }
}
