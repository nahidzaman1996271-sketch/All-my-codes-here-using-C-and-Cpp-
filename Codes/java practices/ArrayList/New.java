import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class New {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println(list);
        list.sort(Collections.reverseOrder());
        System.out.println(list);
        
        ArrayList<Integer> list1 = (ArrayList<Integer>)list.clone();
        System.out.println(list1);

    }
}
