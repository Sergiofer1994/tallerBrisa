package com.trivium.tallerbrisa.product;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DataSeederTest {
    @Mock
    private ProductRepository productRepository;

    @Test
    void runSeedsProductsWhenDatabaseIsEmpty() {
        when(productRepository.count()).thenReturn(0L);
        DataSeeder seeder = new DataSeeder(productRepository);

        seeder.run();

        verify(productRepository).saveAll(anyList());
    }

    @Test
    void runDoesNothingWhenDatabaseAlreadyContainsProducts() {
        when(productRepository.count()).thenReturn(1L);
        DataSeeder seeder = new DataSeeder(productRepository);

        seeder.run();

        verify(productRepository, never()).saveAll(anyList());
    }
}
