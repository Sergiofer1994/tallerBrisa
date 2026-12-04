package com.trivium.tallerbrisa.product;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.trivium.tallerbrisa.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productRepository);
    }

    @Test
    void findAllMapsProductsToResponses() {
        Product product = product(1L, "taza-duna", "Taza Duna", 1800);
        when(productRepository.findAll()).thenReturn(List.of(product));

        List<ProductResponse> responses = productService.findAll();

        assertThat(responses).hasSize(1);
        assertThat(responses.getFirst().slug()).isEqualTo("taza-duna");
        assertThat(responses.getFirst().name()).isEqualTo("Taza Duna");
        verify(productRepository).findAll();
    }

    @Test
    void findAllReturnsEmptyListWhenRepositoryIsEmpty() {
        when(productRepository.findAll()).thenReturn(List.of());

        assertThat(productService.findAll()).isEmpty();
    }

    @Test
    void findBySlugReturnsMappedProduct() {
        Product product = product(2L, "cuenco-bruma", "Cuenco Bruma", 2400);
        when(productRepository.findBySlug("cuenco-bruma")).thenReturn(Optional.of(product));

        ProductResponse response = productService.findBySlug("cuenco-bruma");

        assertThat(response.id()).isEqualTo(2L);
        assertThat(response.slug()).isEqualTo("cuenco-bruma");
        assertThat(response.priceCents()).isEqualTo(2400);
        verify(productRepository).findBySlug("cuenco-bruma");
    }

    @Test
    void findBySlugThrowsWhenProductDoesNotExist() {
        when(productRepository.findBySlug("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.findBySlug("missing"))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Producto no encontrado: missing");
    }

    private Product product(Long id, String slug, String name, long priceCents) {
        return Product.builder()
                .id(id)
                .slug(slug)
                .name(name)
                .description("Descripción artesanal")
                .priceCents(priceCents)
                .color("#aabbcc")
                .type("mug")
                .stock(10)
                .build();
    }
}
