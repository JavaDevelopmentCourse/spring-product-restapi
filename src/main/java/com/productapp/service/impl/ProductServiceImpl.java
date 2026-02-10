package com.productapp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.productapp.config.AppConfig;
import com.productapp.exception.ProductNotFoundException;
import com.productapp.model.dtos.ProductDto;
import com.productapp.model.entities.Product;
import com.productapp.repository.IProductRepository;
import com.productapp.service.IProductService;
import com.productapp.util.ProductMapper;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
public class ProductServiceImpl implements IProductService {

	@Autowired
	private  IProductRepository productRepository;
	@Autowired
	private  ProductMapper productMapper;

	@Override
	public void addProduct(ProductDto productDto) {
		Product product = productMapper.converttoEntity(productDto);
		productRepository.save(product);

	}

	@Override
	public void updateProduct(ProductDto productDto) {
		Product product = productMapper.converttoEntity(productDto);
		// if id available - update else insert
		productRepository.save(product);
	}

	@Override
	public void deleteProduct(int productId) {
		productRepository.deleteById(productId);

	}

	@Override
	
	public List<ProductDto> getAll() {
		List<Product> products = productRepository.findAll();
		System.out.println(products);
		return products.stream().map(product -> productMapper.converttoDto(product)).toList();
		// check if empty throw exception
		// sort by name and return it
//		return null;
	}

	@Transactional
	@Override
	public ProductDto getById(int productId) throws ProductNotFoundException {
		Optional<Product> productOpt = productRepository.findById(productId);
		if (productOpt.isPresent()) {
			Product product = productOpt.get();
			return productMapper.converttoDto(product);
		}else
		 throw new ProductNotFoundException("invalid id");
	}

	@Override
	public List<ProductDto> getByCategory(String category) {
		List<Product> products = productRepository.findByCategory(category);
		System.out.println(products);
		if(products.isEmpty())
			throw new ProductNotFoundException("product with this category not found");
		return products.stream().map(product -> productMapper.converttoDto(product)).toList();
	}

	@Override
	public List<ProductDto> getByBrandAndPayType(String brand, String payment) {
		List<Product> productList=productRepository.findByBrandAndPayType(brand, payment);
		if(productList.isEmpty())
			throw new ProductNotFoundException("product with this brand and payment type not found");
		return productList.stream().map(product -> productMapper.converttoDto(product)).toList();

	}

	@Override
	public List<ProductDto> getByColor(String color) {
		List<Product> listOfColor=productRepository.findByColor(color);
		if(listOfColor.isEmpty())
			throw new ProductNotFoundException("product with this color not found");

		return listOfColor.stream().map(product -> productMapper.converttoDto(product)).toList();

	}

	@Override
	public List<ProductDto> getByCategoryAndDelivery(String category, String delivery) {
		// TODO Auto-generated method stub
		List<Product> productBycategoryAndDelivery=productRepository.findByCategoryAndDelivery(category, delivery);
if (productBycategoryAndDelivery.isEmpty())
	throw new ProductNotFoundException("product with this category and delivery type not found");

return productBycategoryAndDelivery.stream().map(product -> productMapper.converttoDto(product)).toList();


	}

	@Override
	public List<ProductDto> getByNameContains(String name) {
		List<Product> productListContains=productRepository.findByProductNameContains(name);
		if (productListContains.isEmpty())
			throw new ProductNotFoundException("product with this name not found");
		return productListContains.stream().map(product -> productMapper.converttoDto(product)).toList();



	}

	@Override
	public List<ProductDto> getByNameOffers(String name, String offers) {
		List<Product>  productList=productRepository.findByProductOffers(name, offers);
		if (productList.isEmpty())
			throw new ProductNotFoundException("product with this name and offers not found");
		return productList.stream().map(product -> productMapper.converttoDto(product)).toList();


		//return null;
	}

}
