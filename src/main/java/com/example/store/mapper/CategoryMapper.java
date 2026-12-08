package com.example.store.mapper;

import com.example.store.dto.response.CategoryResponse;
import com.example.store.dto.response.ProductResponse;
import com.example.store.entity.Category;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoryMapper {

    public CategoryResponse toDto(Category category) {
        if (category == null) return null;

        CategoryResponse dto = new CategoryResponse();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setCreatedAt(category.getCreatedAt());
        dto.setUpdatedAt(category.getUpdatedAt());

        if (category.getProducts() != null) {
            List<ProductResponse> products = category.getProducts().stream().map(product -> {
                ProductResponse pDto = new ProductResponse();
                pDto.setId(product.getId());
                pDto.setName(product.getName());
                pDto.setDescription(product.getDescription());
                pDto.setPrice(product.getPrice());
                pDto.setStock(product.getStock());
                pDto.setCategoryName(category.getName());
                pDto.setCreatedAt(product.getCreatedAt());
                pDto.setUpdatedAt(product.getUpdatedAt());
                return pDto;
            }).collect(Collectors.toList());
            
            dto.setProducts(products);
        }
        return dto;
    }
}