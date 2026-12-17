abstract class Instrument{
    abstract void play();
    abstract void adjust();

    public void compose(){
        System.out.println("Composing music for "+getClass().getSimpleName());
    }
}

class Guitar extends Instrument{

    public void play(){
        System.out.println("In the playing method of guitar");
    }

    public void adjust(){
        System.out.println("Adjusting the strings of guitar");
    }
}
class Keyboard extends Instrument{

    public void play(){
        System.out.println("In the playing method of Keyboard");
    }

    public void adjust(){
        System.out.println("Adjusting the keys of Keyboard");
    }
}
class Violin extends Instrument{

    public void play(){
        System.out.println("In the playing method of Violin");
    }

    public void adjust(){
        System.out.println("Adjusting the strings of Violin");
    }
}

public class TesterClass {
    public static void main(String[] args){
        Guitar g = new Guitar();
        System.out.println("Guitar Class: ");
        g.play();
        g.adjust();
        g.compose();

        Keyboard k = new Keyboard();
        System.out.println("Keyboard Class: ");
        k.play();
        k.adjust();
        k.compose();

        Violin v = new Violin();
        System.out.println("Violin Class: ");
        v.play();
        v.adjust();
        v.compose();

    }
}
