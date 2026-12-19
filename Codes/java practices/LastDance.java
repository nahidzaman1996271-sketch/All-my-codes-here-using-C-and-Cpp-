import java.util.*;

public class LastDance {
    public static void main(String[] args) {

        ArrayList<Integer> scores = new ArrayList<>(List.of(40, 75, 90, 75, 55, 90, 30, 75));
        scores.add(85);
        System.out.println(scores.get(0));
        scores.set(0, 50);
        System.out.println(scores.contains(90));
        System.out.println(scores.indexOf(75));
        System.out.println(scores.lastIndexOf(75));
        var count = Collections.frequency(scores, 75);
        scores.removeIf(x -> x < 50);
        scores.replaceAll(x -> x + 5);
        System.out.println(Collections.max(scores));
        System.out.println(Collections.min(scores));
        Collections.swap(scores, 0, 1);
        Collections.sort(scores);
        Collections.reverse(scores);
        scores.forEach(x -> System.out.println(x));

    }
}
