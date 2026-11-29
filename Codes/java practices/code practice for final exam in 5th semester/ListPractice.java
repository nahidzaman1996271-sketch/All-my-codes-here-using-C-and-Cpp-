import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListPractice {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        // list.add("Dog");
        // list.add("Cat");
        // list.add("Cow");

        // System.out.println(list);

        // list.add(1, "Penguin");
        // System.out.println(list);

        // ArrayList<String> extra = new ArrayList<>();
        // extra.add("Pig");
        // extra.add("Hen");
        // list.addAll(extra);
        // System.out.println(list);

        // list.remove(0);
        // System.out.println(list);
        // list.remove("Hen");
        // System.out.println(list);

        // list.removeAll(extra);
        // System.out.println(list);

        // ArrayList<Integer> nums = new ArrayList<>();
        // nums.add(1);
        // nums.add(2);
        // nums.add(3);
        // nums.add(4);
        // nums.add(5);
        // System.out.println(nums);

        // ArrayList<Integer> cloneNums = (ArrayList<Integer>)nums.clone();
        // System.out.println(cloneNums);

        // ArrayList<String> stringClone = (ArrayList<String>)list.clone();
        // System.out.println(stringClone);

        // ArrayList<String> name = new ArrayList<>();
        // name.add("Nahid");
        // name.add("Mahmuda");
        // name.add("Ifti");
        // System.out.println(name);

        // ArrayList<String> name2 = new ArrayList<>();
        // name2.add("Sazon");
        // name2.add("Sumon");
        // name2.add("Mashuk");

        // name2.addAll(name);

        // System.out.println();
        // System.out.println("After adding the name: "+name2);

        // name2.removeAll(name);
        // System.out.println();
        // System.out.println("After removing the name: "+name2);

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        System.out.println(nums);
        
        ArrayList<Integer> numClone = (ArrayList<Integer>) nums.clone();
        
        numClone.subList(1, 3).clear();
        System.out.println();
        System.out.println("This is using the subList: "+numClone);

    }
}
