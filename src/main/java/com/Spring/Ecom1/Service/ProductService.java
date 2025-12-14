package com.Spring.Ecom1.Service;

import com.Spring.Ecom1.Model.Product;
import com.Spring.Ecom1.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    public ProductRepo repo;

    public Product getProductbyid(int id) {
        return repo.findById(id).orElse(null);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();

    }


    public Product addOrUpdateProduct(  Product product,MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        return repo.save(product);
    }
    public void deleteProduct(int id) {

        repo.deleteById(id);
    }

    public List<Product> getlistofproducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}
