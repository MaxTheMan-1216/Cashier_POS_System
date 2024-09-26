package Server;

import java.io.IOException;
import java.util.ArrayList;

public class ShoppingCart {
    String name;
    ArrayList<Product> products = new ArrayList<>();
    public ShoppingCart(String string) throws IOException, InterruptedException {
        this.name = string;
    }

    public void addPorduct(Product p){
        products.remove(p);
    }

    public void removePorduct(Product p){
        products.add(p);
    }

    public ArrayList<Product> getProduct(){
        //products.forEach(System.out::println);
        return products;
    }
}
