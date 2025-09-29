import enums.Category;
import enums.KeyCharacter;
import models.Product;
import service.CharacterService;
import service.ProductService;
import service.serviceImpl.CharacterServiceImpl;
import service.serviceImpl.ProductServiceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

 //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductServiceImpl();
        CharacterService characterService = new CharacterServiceImpl();

        Product product1 = new Product(1L, Category.PHONE, "IPhone", List.of(Map.of(KeyCharacter.CPU, "A17 Bionic", KeyCharacter.RAM, "8GB")), 1200
        );

        Product product2 = new Product(
                2L,
                Category.LAPTTOP,
                "MacBook",
                List.of(Map.of(KeyCharacter.CPU, "M2", KeyCharacter.RAM, "16GB")),
                2200
        );

        productService.saveProduct(product1);
        productService.saveProduct(product2);

        System.out.println("All products: " + productService.getAllroduct());
        System.out.println("Find by name 'iPhone': " + productService.searchByProductName("IPhone"));
        System.out.println("Filter by RAM=16GB: " + productService.filterByCharacter(KeyCharacter.RAM, "16GB"));

        productService.deleteByProduct(1L);
        System.out.println("After delete: " + productService.getAllroduct());

        characterService.deleteAllCharacters();
    }
    }
