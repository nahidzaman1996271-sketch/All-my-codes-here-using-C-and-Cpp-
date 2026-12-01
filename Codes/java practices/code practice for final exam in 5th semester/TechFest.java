import java.util.ArrayList;
import java.util.Collections;

public class TechFest {
    public static void main(String[] args) {

        ArrayList<String> SWE = new ArrayList<>();
        ArrayList<String> CSE = new ArrayList<>();

        SWE.add("Alice");
        SWE.add("Bob");
        SWE.add("Charlie");

        CSE.add("David");
        CSE.add("Eva");
        CSE.add("Frank");
        System.out.println("Initial SWE students: " + SWE);
        System.out.println("Initial CSE students: " + CSE);
        System.out.println("Question 1 is done");

        ArrayList<String> FinalList = new ArrayList<>();
        FinalList.addAll(SWE);
        FinalList.addAll(CSE);
        System.out.println("Total finalList: " + FinalList);
        System.out.println("Question 2 is done");

        FinalList.set(FinalList.indexOf("Alice"), "Grace");
        System.out.println("After replacing the Alice: " + FinalList);
        System.out.println("Question 3 is done");

        System.out.println("The First participant of the finalList is: " + FinalList.get(0));
        System.out.println("The last participant of the finalList is: " + FinalList.get(FinalList.size() - 1));
        System.out.println("Question 4 is done");

        int count = FinalList.lastIndexOf("David");
        if (count != 0) {
            System.out.println("David is in the finalList: " + count);
        } else {
            System.out.println("David is not in the list");
        }

        System.out.println("Question 5 is done");
        FinalList.removeAll(CSE);
        System.out.println("After removing CSE: " + FinalList);
        System.out.println("Question 6 is done");
        
        System.out.println("The size of the Finalist: " + FinalList.size());
        System.out.println("Question 7 is done");
        
        FinalList.clear();
        System.out.println("Question 8 is done");

        
        System.out.println("Question 7 is done");

        int n = FinalList.size();
        if(n>0){
            System.out.println("The list is Empty!");
        }
        else{
            
            System.out.println("The list is not Empty!");
        }
    }
}
