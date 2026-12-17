import java.util.ArrayList;

public class TechFest {
    public static void main(String[] args) {
        ArrayList<String> SWE = new ArrayList<>();
        SWE.add("Alice");
        SWE.add("Bob");
        SWE.add("Charlie");

        ArrayList<String> CSE = new ArrayList<>();
        CSE.add("David");
        CSE.add("Eva");
        CSE.add("Frank");

        ArrayList<String> FinalList = new ArrayList<>();
        FinalList.addAll(SWE);
        FinalList.addAll(CSE);

        FinalList.set(FinalList.indexOf("Alice"), "Grace");

        System.out.println(FinalList.get(0));
        System.out.println(FinalList.get(FinalList.size() - 1));

        int x = FinalList.lastIndexOf("David");
        if (x != -1) {
            System.out.println("David index: " + x);
        } else {
            System.out.println("David is not in the list.");
        }

        FinalList.removeAll(CSE);
        System.out.println("The size: " + FinalList.size());

        FinalList.clear();
        if (FinalList.size()>0) {
            System.out.println("The list is not empty!");
        } else {
            System.out.println("The list is empty!");
        }
    }
}