package com.example.techshop.service.specification;

import com.example.techshop.domain.Brand;
import com.example.techshop.domain.Product;
import com.example.techshop.domain.Product_;
import com.example.techshop.domain.Category;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class ProductSpec {

    public static Specification<Product> nameLike(String name) {
        return (root, query, criteriaBuilder)
                -> criteriaBuilder.like(root.get(Product_.NAME), "%" + name + "%");
    }

    public static Specification<Product> searchProducts(String name) {
        return Specification.where(nameLike(name));
    }

    public static Specification<Product> hasCategories(List<String> categoryName) {
        return (root, query, criteriaBuilder) -> {
            if (categoryName == null || categoryName.isEmpty()) {
                return criteriaBuilder.conjunction();
            }

            Join<Product, Category> categoryJoin = root.join("categories");
            return categoryJoin.get("name").in(categoryName);
        };
    }

    public static Specification<Product> hasBrands(List<String> brandName) {
        return (root, query, criteriaBuilder) -> {
            if (brandName == null || brandName.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            Join<Product, Brand> brandJoin = root.join("brands");
            return brandJoin.get("name").in(brandName);
        };
    }

}
