package com.Barad.Controller;

import java.awt.Image;
import java.io.IOException;
import java.security.Provider.Service;
import java.security.PublicKey;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.Barad.Module.Product;
import com.Barad.Service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
	ProductService service;

    @RequestMapping("/")
    public String home() 
    {
        return "hello i am working";
    }
    
    @RequestMapping("get")
    public ResponseEntity<List<Product>>  find()
    {
    		return new ResponseEntity<>(service.getData(),HttpStatus.ACCEPTED) ;
    }
    
    
     
//    @PostMapping("/add")
//     public String store(@RequestBody Product product)
//     {
//    	    service.save(product);
//    		return "Added";
//      }
    
    @GetMapping("/get/{id}")
    public ResponseEntity<Product> getProductId(@PathVariable int id) {

        Product product = service.getProductId(id);

        if (product != null) {
            return  new ResponseEntity<>(product,HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/add")
    public ResponseEntity<Product> store(@RequestPart Product product,@RequestPart MultipartFile imageFile) throws IOException {

        System.out.println("called add");

        Product product2 = service.save(product, imageFile);

        return new ResponseEntity<>(product2, HttpStatus.CREATED);
    }
    
    
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updatedData(
            @PathVariable int id,
            @RequestPart Product product,
            @RequestPart MultipartFile imageFile) throws IOException {
    			product.setId(id);
            Product product2 = null;
            product2 = service.save(product, imageFile);

        return new ResponseEntity<>("Updated", HttpStatus.ACCEPTED);
    }
    
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteData(@PathVariable int id)
    {
    		service.deleteData(id);
    		return new ResponseEntity<>("Deleted" , HttpStatus.OK);
    		
    }
}