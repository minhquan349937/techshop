package com.example.techshop.service;

import com.example.techshop.domain.Brand;
import com.example.techshop.domain.Product;
import com.example.techshop.repository.BrandRepository;
import com.example.techshop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BrandService {

    private final BrandRepository brandRepository;
    private final ProductRepository productRepository;

    public Long countProductByBrandId(Long brandId) {
        Optional<Product> list = productRepository.findById(brandId);
        return list.stream().count();
    }

    public List<Brand> findAll() {
        return brandRepository.findAll();
    }

    public Brand getBrandById(long id) {
        return brandRepository.getById(id);
    }

    public Brand save(Brand brand) {
        return brandRepository.save(brand);
    }

    public void deleteBrandById(long id) {
        brandRepository.deleteById(id);
    }

    public List<Brand> findAllByIds(List<Long> ids) {
        return brandRepository.findAllById(ids);
    }


}
