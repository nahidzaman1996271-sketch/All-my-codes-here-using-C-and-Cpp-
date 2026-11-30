import java.util.ArrayList;
import java.util.Collections;

public class Fest {
    public static void main(String[] args){

        ArrayList<String> list = new ArrayList<>();
        list.add("A"); //0
        list.add("B"); //1
        list.add("C"); //2
        list.add("D");
        list.add("E");
        System.out.println("Initial list: "+list);
        System.out.println("Question 1 is done");
        
        list.add(2,"X");
        System.out.println("After adding the x: "+list);
        System.out.println("Question 2 is done");
        
        list.set(list.indexOf("D"),"Z");
        System.out.println("After setting the Z: "+list);
        System.out.println("Question 3 is done");
        
        list.remove(1);
        System.out.println("After removing the second element: "+list);
        System.out.println("Question 4 is done");
        
        ArrayList<String> junk = new ArrayList<>();
        junk.add("A");
        junk.add("X");
        list.removeAll(junk);
        System.out.println("After removing the junk: "+list);
        System.out.println("Question 5 is done");
        
        var count = list.size();
        if(count > 0){
            System.out.println("Non-empty: "+count);
        }
        else{
            System.out.println("Empty");
        }
        System.out.println("Question 6 is done");
        
        ArrayList<String> newItems = new ArrayList<>();
        newItems.add("M");
        newItems.add("N");
        list.addAll(0,newItems);
        System.out.println("After adding the M and N: "+list);
        System.out.println("Question 7 is done");
        
        if(list.contains("Q")){
            System.out.println("Found Q: "+list.indexOf("Q"));
        }
        else{
            System.out.println("Not found: Q");
        }
        System.out.println("Question 8 is done");
        
        Collections.sort(list);
        System.out.println("Question 9 is done");
        
        System.out.println(list);
        list.clear();
        System.out.println("After removing all the things fromt the list: "+list);
        System.out.println("Question 10 is done");
        
    }
}
