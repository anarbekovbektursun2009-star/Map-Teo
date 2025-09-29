package service.serviceImpl;

import db.DataBase;
import enums.KeyCharacter;
import models.Product;
import service.ProductService;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    @Override
    public void saveProduct(Product product) {
            DataBase.productList.add(product);
    }

    @Override
    public void updateProduct(Long id, Product newProduct) {
        try {
            boolean found = false;
            for (int i = 0; i < DataBase.productList.size(); i++) {
                if (DataBase.productList.get(i).getId().equals(id)) {
                    DataBase.productList.set(i, newProduct);
                    found = true;
                    System.out.println("Succes!");
                    break;
                }
            }
            if (!found) {
                throw new RuntimeException("Product not found!");
            }
        } catch (Exception e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    @Override
    public Product getByIdProduct(Long id) {
        try {
            for (Product product : DataBase.productList) {
                if (product.getId().equals(id)) {
                    return product;
                }
            }
            throw new RuntimeException("Product not found!");
        } catch (Exception e) {
            System.out.println("Get by id error: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Product> searchByProductName(String name) {
        List<Product> result = new ArrayList<>();
        for (Product product : DataBase.productList) {
            if (product.getName().equalsIgnoreCase(name)) {
                result.add(product);
            }
        }
        return result;
    }

    @Override
    public List<Product> filterByCharacter(KeyCharacter key, String value) {
        List<Product> result = new ArrayList<>();
        for (Product product : DataBase.productList) {
            for (int i = 0; i < product.getCharacteristics().size(); i++) {
                if (product.getCharacteristics().get(i).containsKey(key) &&
                        product.getCharacteristics().get(i).get(key).equalsIgnoreCase(value)) {
                    result.add(product);
                    break;
                }
            }
        }
        return result;
    }

    @Override
    public void sortByCharacter(KeyCharacter key) {
        for (int i = 0; i < DataBase.productList.size() - 1; i++) {
            for (int j = i + 1; j < DataBase.productList.size(); j++) {
                if (DataBase.productList.get(i).getCharacteristics().getFirst().getOrDefault(key, "")
                        .compareTo(DataBase.productList.get(j).getCharacteristics().getFirst().getOrDefault(key, "")) > 0) {

                    DataBase.productList.set(i,DataBase.productList.set(j, DataBase.productList.get(i)));
                }
            }
        }
        System.out.println("Products succes sorted!");
    }

    @Override
    public void deleteByProduct(Long id) {
        Product toDelete = null;
        for (Product p : DataBase.productList) {
            if (p.getId().equals(id)) {
                toDelete = p;
                break;
            }
        }
        if (toDelete != null) {
            DataBase.productList.remove(toDelete);
        }
    }

    @Override
    public List<Product> getAllroduct() {
        return DataBase.productList;
    }

}
