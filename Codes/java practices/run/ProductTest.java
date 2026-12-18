package run;

import shop.Product;

public class ProductTest {
    public static void main(String[] args) {
        Product p = new Product();
        p.setQuantity(-10);
        p.setQuantity(50);
        p.setName("Notebook");
        System.out.println("Final name: "+p.getName());
        System.out.println("Final Quantity: "+p.getQuantity());
    }
}
