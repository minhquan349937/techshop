package com.example.techshop.service;

import com.example.techshop.domain.Category;
import com.example.techshop.domain.Product;
import com.example.techshop.repository.CategoryRepository;
import com.example.techshop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public Long countProductByCategoryId(Long categoryId) {
        Optional<Product> list = productRepository.findById(categoryId);
        return list.stream().count();
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(long id) {
        return categoryRepository.getById(id);
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    public void deleteCategoryById(long id) {
        categoryRepository.deleteById(id);
    }

    public List<Category> findAllByIds(List<Long> ids) {
        return categoryRepository.findAllById(ids);
    }


}
