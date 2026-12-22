package com.ecommerce;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(ProductRepository repository) {
        return args -> {
            // Delete old dummy products and load NEEL AMRU flowers
            repository.deleteAll();
            
            // SINGLE FLOWERS
            repository.save(new Product("Single Rose", 100, "Handmade Red Rose - Pipe Cleaner"));
            repository.save(new Product("Single Tulip", 90, "Handmade Pink Tulip"));
            repository.save(new Product("Single Lily", 120, "Handmade Lily"));
            repository.save(new Product("Single Sunflower", 150, "Handmade Sunflower"));
            repository.save(new Product("Single Gerbera", 150, "Handmade Gerbera"));
            
            // WRAPPED BOUQUET
            repository.save(new Product("Wrapped Rose Bouquet", 140, "Rose with Premium Wrapping"));
            repository.save(new Product("Wrapped Tulip Bouquet", 160, "Tulip with Premium Wrapping"));
            repository.save(new Product("Wrapped Lily Bouquet", 170, "Lily with Premium Wrapping"));
            repository.save(new Product("Wrapped Sunflower Bouquet", 190, "Sunflower with Premium Wrapping"));
            repository.save(new Product("Wrapped Gerbera Bouquet", 190, "Gerbera with Premium Wrapping"));
            
            // BOUQUETS
            repository.save(new Product("2 Flowers Bouquet", 250, "Custom 2 Flower Bouquet"));
            repository.save(new Product("3 Flowers Bouquet", 350, "Best Seller - 3 Flower Bouquet"));
            repository.save(new Product("5 Flowers Bouquet", 500, "Beautiful 5 Flower Bouquet"));
            repository.save(new Product("7 Flowers Bouquet", 700, "Premium 7 Flower Bouquet"));
            repository.save(new Product("9 Flowers Bouquet", 900, "Grand 9 Flower Bouquet"));
            repository.save(new Product("11 Flowers Bouquet", 1100, "Luxury 11 Flower Bouquet"));
            repository.save(new Product("15 Flowers Bouquet", 1600, "Ultimate Celebration Bouquet"));
            repository.save(new Product("Custom Bouquet", 0, "Price based on your choice - DM us"));
            
            // FLOWER ON CARD
            repository.save(new Product("Rose on Card", 170, "Just For You - Rose Card"));
            repository.save(new Product("Tulip on Card", 190, "Thank You So Much - Tulip Card"));
            repository.save(new Product("Lily on Card", 200, "Best Wishes Always - Lily Card"));
            repository.save(new Product("Sunflower on Card", 230, "You Are My Sunshine Card"));
            repository.save(new Product("Gerbera on Card", 250, "Smile & Stay Positive Card"));

            System.out.println("===== NEEL AMRU - " + repository.count() + " Products Added =====");
        };
    }
}