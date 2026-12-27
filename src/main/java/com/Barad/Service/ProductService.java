package com.Barad.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Barad.Module.Product;
import com.Barad.Repo.ProductRepo;

@Service
public class ProductService {
	@Autowired
	ProductRepo repo;
	
	public List<Product> getData()
	{
		 return repo.findAll();
	}

	public Product save(Product product, MultipartFile imageFile) throws IOException {
		
		product.setFileName(imageFile.getOriginalFilename());
		product.setFileType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		return repo.save(product);		
	}

	public Product getProductId(int id) {
	    return repo.findById(id).orElse(null);
	}

	public void deleteData(int id) 
	{
		repo.deleteById(id);
	}
}
