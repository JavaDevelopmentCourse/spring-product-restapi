package com.productapp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.productapp.model.dtos.BrandDto;
import com.productapp.model.entities.Brand;
import com.productapp.repository.IBrandRepository;
import com.productapp.service.IBrandService;
import com.productapp.util.ProductMapper;

import lombok.RequiredArgsConstructor;

@Service
public class BrandServiceImpl implements IBrandService{
	@Autowired
	private IBrandRepository brandRepository;
	@Autowired
	private ProductMapper productMapper;

	@Override
	public void addBrand(BrandDto brandDto) {
		Brand brand = productMapper.converttoBrandEntity(brandDto);
		brandRepository.save(brand);
		
	}

	@Override
	public void updateBrand(BrandDto brandDto) {
		Brand brand = productMapper.converttoBrandEntity(brandDto);
		brandRepository.save(brand);
	}

	@Override
	public void deleteBrand(int brandId) {
		brandRepository.deleteById(brandId);
		
	}

	@Override
	public List<BrandDto> getAll() {
		return null;
	}

	@Override
	public BrandDto getById(int brandId) {
		Optional<Brand> optbrand = brandRepository.findById(brandId);
		if(optbrand.isPresent()) {
			Brand brand = optbrand.get();
			return productMapper.converttoBrandDto(brand);
		}
		return null;
	}

}
