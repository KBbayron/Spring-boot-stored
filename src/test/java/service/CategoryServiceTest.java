package service;

import com.example.store.dto.response.CategoryResponse;
import com.example.store.entity.Category;
import com.example.store.mapper.CategoryMapper;
import com.example.store.repository.CategoryRepository;
import com.example.store.service.CategoryService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // Activa las herramientas de simulación (Mocks)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository; // Simulamos la BD

    @Mock
    private CategoryMapper categoryMapper; // Simulamos el Mapper

    @InjectMocks
    private CategoryService categoryService; // La clase real que vamos a probar

    @Test
    void shouldReturnCategoriesFromService() {
        // 1. SETUP (Preparamos los datos falsos)
        Category fakeEntity = new Category();
        fakeEntity.setName("Electronics");
        
        CategoryResponse fakeDto = new CategoryResponse();
        fakeDto.setName("Electronics");

        // Le decimos a los Mocks qué deben responder cuando el Service los llame
        when(categoryRepository.findAll()).thenReturn(List.of(fakeEntity));
        when(categoryMapper.toDto(fakeEntity)).thenReturn(fakeDto);

        // 2. ACT (Llamamos a la lógica real del Service)
        List<CategoryResponse> result = categoryService.getAllCategoriesWithProducts();

        // 3. ASSERT (Verificamos que devolvió lo esperado)
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Electronics");
    }
}