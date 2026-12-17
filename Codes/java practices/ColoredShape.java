interface Shape{

}

interface Colorable{
    void fillColor();
}

public class ColoredShape implements Shape, Colorable {
    
    public void fillColor(){
        System.out.println("Fill the shape with color.");
    }

    public static void main(String[] args){
        ColoredShape cs = new ColoredShape();
        cs.fillColor();
    }
}
