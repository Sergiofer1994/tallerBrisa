package com.trivium.tallerbrisa.product;

import java.util.List;

import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!prod")
public class DataSeeder implements SmartInitializingSingleton {
    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void afterSingletonsInstantiated() {
        if (productRepository.count() > 0) {
            return;
        }

        productRepository.saveAll(List.of(
                Product.builder().slug("taza-duna").name("Taza Duna").description("Taza artesanal con esmalte arena y una silueta suave.").priceCents(1800).color("#d6b58a").type("mug").stock(12).build(),
                Product.builder().slug("cuenco-bruma").name("Cuenco Bruma").description("Cuenco amplio en gris húmedo, pensado para la mesa diaria.").priceCents(2400).color("#a9aaa7").type("bowl").stock(10).build(),
                Product.builder().slug("jarron-ola").name("Jarrón Ola").description("Jarrón escultórico con textura ondulada inspirada en el mar.").priceCents(5600).color("#4d7478").type("vase").stock(5).build(),
                Product.builder().slug("plato-sal").name("Plato Sal").description("Plato de gres blanco con bordes irregulares y tonos cálidos.").priceCents(2200).color("#ece6da").type("plate").stock(18).build(),
                Product.builder().slug("vasos-arcilla-set-de-4").name("Vasos Arcilla set de 4").description("Cuatro vasos de arcilla mate, cada pieza conserva su carácter.").priceCents(3800).color("#b86643").type("glasses").stock(8).build(),
                Product.builder().slug("fuente-ceniza").name("Plato Ceniza").description("Cenicero de gres artesanal en tono ceniza.").priceCents(2300).color("#77736d").type("platter").stock(7).build()
        ));
    }
}