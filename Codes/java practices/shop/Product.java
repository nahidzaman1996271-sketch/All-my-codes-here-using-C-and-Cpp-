package shop;

public class Product {
    private String name;
    private int quantity;

    public void setName(String name){
        this.name=name;
    }

    public void setQuantity(int quantity){
        if(quantity>0){
            this.quantity=quantity;
        }
        else{
            System.out.println("Enter the value greater than zero.");
        }
    }

    public String getName(){
        return name;
    }

    public int getQuantity(){
        return quantity;
    }
}
