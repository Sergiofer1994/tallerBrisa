package com.trivium.tallerbrisa.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.stream.StreamSupport;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DataSeederTest {
    @Mock
    private ProductRepository productRepository;

    @Captor
    private ArgumentCaptor<Iterable<Product>> productsCaptor;

    @Test
    void seedsProductsWhenDatabaseIsEmpty() {
        when(productRepository.count()).thenReturn(0L);
        DataSeeder seeder = new DataSeeder(productRepository);

        seeder.afterSingletonsInstantiated();

        verify(productRepository).saveAll(productsCaptor.capture());
        Product platoCeniza = StreamSupport.stream(productsCaptor.getValue().spliterator(), false)
                .filter(product -> "fuente-ceniza".equals(product.getSlug()))
                .findFirst()
                .orElseThrow();
        assertEquals("Plato Ceniza", platoCeniza.getName());
        assertEquals("Cenicero de gres artesanal en tono ceniza.",
                platoCeniza.getDescription());
        assertEquals(2300, platoCeniza.getPriceCents());
    }

    @Test
    void doesNothingWhenDatabaseAlreadyContainsProducts() {
        when(productRepository.count()).thenReturn(1L);
        DataSeeder seeder = new DataSeeder(productRepository);

        seeder.afterSingletonsInstantiated();

        verify(productRepository, never()).saveAll(anyList());
    }
}