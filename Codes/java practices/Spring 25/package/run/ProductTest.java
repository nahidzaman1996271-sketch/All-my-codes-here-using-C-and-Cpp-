package run;

import shop.Product;

public class ProductTest {
    public static void main(String[] args){
        Product p = new Product("Notebook", 50);
        p.setQuantity(-50);
        System.out.println("File name: "+p.getName());
        System.out.println("Final Quantity: "+p.getQuantity());
    }
}
