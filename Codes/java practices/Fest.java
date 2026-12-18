import java.util.ArrayList;
import java.util.Collections;

public class Fest {
    public static void main(String[] args){
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");

        list.set(list.indexOf("D"),"Z");
        list.remove(1);

        ArrayList<String> junk = new ArrayList<>();
        junk.add("A");
        junk.add("X");
        list.removeAll(junk);

        var size = list.size();
        if(size>0){
            System.out.println("Non empty: "+size);
        }
        else{
            System.out.println("Empty");
        }
        
        ArrayList<String> newItems = new ArrayList<>();
        newItems.add("M");
        newItems.add("N");
        list.addAll(0,newItems);
        
        Collections.addAll(0, list, "M", "N");

        Collections.sort(list);


    }
}
