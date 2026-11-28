import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListPractice {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Dog");
        list.add("Cat");
        list.add("Cow");

        System.out.println(list);

        list.add(1, "Penguin");
        System.out.println(list);

        ArrayList<String> extra = new ArrayList<>();
        extra.add("Pig");
        extra.add("Hen");
        list.addAll(extra);
        System.out.println(list);

        list.remove(0);
        System.out.println(list);
        list.remove("Hen");
        System.out.println(list);

        list.removeAll(extra);
        System.out.println(list);

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        System.out.println(nums);
    }
}
