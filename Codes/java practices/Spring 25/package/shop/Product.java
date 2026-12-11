package shop;

public class Product {
    private String name;
    private int quantity;

    public Product(String name, int quantity){
        this.name = name;
        this.quantity = quantity;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setQuantity(int quantity){
        if(quantity < 0)
        {
            System.out.println("Quantity cannot be negative. Update ignored.");
        }
        else{
            this.quantity = quantity;
        }
    }

    public int getQuantity(){
        return quantity;
    }
}
