package models;

import enums.Category;
import enums.KeyCharacter;

import java.util.List;
import java.util.Map;

public class Product {
    private Long id;
    private Category category;
    private String name;
    private List<Map<KeyCharacter,String>> characteristics;
    private int price;


    public Product() {
    }

    public Product(Long id, Category category, String name, List<Map<KeyCharacter, String>> list, int price) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.characteristics = list;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Map<KeyCharacter, String>> getCharacteristics() {
        return characteristics;
    }

    public void setCharacteristics(List<Map<KeyCharacter, String>> characteristics) {
        this.characteristics = characteristics;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product: " +
                "id=" + id +
                ", category=" + category +
                ", name='" + name + '\'' +
                ", characteristics=" + characteristics +
                ", price=" + price +"$"+
                "\n";
    }
}
