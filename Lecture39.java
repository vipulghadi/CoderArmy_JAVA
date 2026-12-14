import java.util.*;


public class Lecture39 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        ArrayList<Integer> salaries = new ArrayList<>();

        salaries.add(25000);
        salaries.add(45000);
        salaries.add(30000);
        salaries.add(60000);
        salaries.add(15000);

        salaries.stream()
                .filter(x->x>30000)
                .forEach(System.out::println);
    }
}
