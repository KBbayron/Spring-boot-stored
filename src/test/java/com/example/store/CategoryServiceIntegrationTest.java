package com.example.store;

import com.example.store.dto.response.CategoryResponse;
import com.example.store.entity.Category;
import com.example.store.entity.Product;
import com.example.store.mapper.CategoryMapper;
import com.example.store.repository.CategoryRepository;
import com.example.store.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest // 1. Levanta una BD real (H2) solo para este test
@Import({CategoryService.class, CategoryMapper.class}) // 2. Importa las clases que no son repositorios
class CategoryServiceIntegrationTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategoryService categoryService;

    @Test
    void shouldFetchCategoriesAndProductsFromDatabase() {
        // 1. SETUP (Guardamos datos reales en la BD falsa)
        Category category = new Category();
        category.setName("Books");
        
        Product product = new Product();
        product.setName("Harry Potter");
        
        category.setProducts(List.of(product));
        categoryRepository.save(category);

        // 2. ACT (Llamamos al flujo real de la aplicación)
        List<CategoryResponse> result = categoryService.getAllCategoriesWithProducts();

        // 3. ASSERT (Comprobamos que la BD, el Service y el Mapper hicieron su trabajo)
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Books");
        assertThat(result.get(0).getProducts()).hasSize(1);
        assertThat(result.get(0).getProducts().get(0).getName()).isEqualTo("Harry Potter");
    }
}