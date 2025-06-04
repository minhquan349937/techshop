package com.example.techshop.controller.client;

import com.example.techshop.domain.Product;
import com.example.techshop.domain.DTO.ProductSearchDTO;
import com.example.techshop.repository.ProductRepository;
import com.example.techshop.service.specification.ProductSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductSearchController {

    private final ProductRepository productRepository;

    @GetMapping("/search")
    public ResponseEntity<List<ProductSearchDTO>> searchProducts(@RequestParam String name) {
        // Use the specification to search for books by name
        List<Product> products = productRepository.findAll(ProductSpec.nameLike(name));

        // Convert Book entities to DTOs for the response
        List<ProductSearchDTO> result = products.stream()
                .map(this::convertToDTO)
                .limit(10) // Limit results to improve performance
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    private ProductSearchDTO convertToDTO(Product product) {
        ProductSearchDTO dto = new ProductSearchDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setImage(product.getImage());

        return dto;
    }

}
