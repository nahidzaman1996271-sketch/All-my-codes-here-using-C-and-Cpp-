import java.util.*;

public class ListPractice {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("Dhaka");
        list.add("Khulna");
        list.add("Rajshahi");
        System.out.println(list);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter city to remove: ");
        String city = sc.nextLine();

        list.remove(city);
        Collections.swap(list,0,1);
        System.out.println(list);

    }
}
