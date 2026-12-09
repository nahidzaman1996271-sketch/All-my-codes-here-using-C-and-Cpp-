abstract class Instrument{
    abstract void play();
    abstract void adjust();

    private String name;

    public Instrument(String name){
        this.name = name;
    }

    public void compose(){
        System.out.println("Composing music for "+name);
    }
}

class Guitar extends Instrument{
    public Guitar(){
        super("Guitar");
    }

    void play(){
        System.out.println("In the playing method of Guitar");
    }

    void adjust(){
        System.out.println("Adjusting the string of Guitar");
    }
}

class Keyboard extends Instrument{
    public Keyboard(){
        super("Keyboard");
    }

    void play(){
        System.out.println("In the playing method of Keyboard");
    }

    void adjust(){
        System.out.println("Adjusting the keys of Keyboard");
    }
}

class Violin extends Instrument{
    public Violin(){
        super("Violin");
    }

    void play(){
        System.out.println("In the playing method of Violin");
    }

    void adjust(){
        System.out.println("Adjusting the strings of Violin");
    }
}


public class TesterClass {
    public static void main(String[] args) {
        System.out.println("Guitar class: ");
        Guitar g = new Guitar();
        g.play();
        g.adjust();
        g.compose();

        System.out.println("Keyboard class: ");
        Keyboard k = new Keyboard();
        k.play();
        k.adjust();
        k.compose();

        System.out.println("Violin class: ");
        Violin v = new Violin();
        v.play();
        v.adjust();
        v.compose();


    }
}
