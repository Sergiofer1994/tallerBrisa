package com.trivium.tallerbrisa.product;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {
    @Mock
    private ProductService productService;

    private ProductController productController;

    @BeforeEach
    void setUp() {
        productController = new ProductController(productService);
    }

    @Test
    void findAllDelegatesToService() {
        ProductResponse response = new ProductResponse(
                1L, "taza-duna", "Taza Duna", "Descripción", 1800, "#d6b58a", "mug", 12);
        when(productService.findAll()).thenReturn(List.of(response));

        List<ProductResponse> result = productController.findAll();

        assertThat(result).containsExactly(response);
        verify(productService).findAll();
    }

    @Test
    void findBySlugDelegatesSlugToService() {
        ProductResponse response = new ProductResponse(
                2L, "cuenco-bruma", "Cuenco Bruma", "Descripción", 2400, "#a9aaa7", "bowl", 10);
        when(productService.findBySlug("cuenco-bruma")).thenReturn(response);

        ProductResponse result = productController.findBySlug("cuenco-bruma");

        assertThat(result).isEqualTo(response);
        verify(productService).findBySlug("cuenco-bruma");
    }
}
