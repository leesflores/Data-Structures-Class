import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

public class Duplicates {

    public static boolean noDuplicates(List<Integer> list) {

        int number_of_duplicates = 0;

        for(int i = 0; i < list.size(); i++) {
            for(int j = 0; j < list.size(); j++) {
                if (i!=j && list.get(i) == list.get(j)) {
                    number_of_duplicates += 1;
                }
            }
        }

        return number_of_duplicates == 0;
    }

    public static void main(String[] args) {
        LinkedList<Integer> Test1 = new LinkedList<>();

        LinkedList<Integer> Test2 = new LinkedList<>();
        Test2.add(-1);
        Test2.add(1);

        ArrayList<Integer> Test3 = new ArrayList<>();
        Test3.add(4);
        Test3.add(22);
        Test3.add(100);
        Test3.add(99);
        Test3.add(1);
        Test3.add(5);
        Test3.add(7);

        ArrayList<Integer> Test4 = new ArrayList<>();
        Test4.add(4);
        Test4.add(22);
        Test4.add(100);
        Test4.add(99);
        Test4.add(22);
        Test4.add(5);
        Test4.add(7);


        // testing
        System.out.println(noDuplicates(Test1));
        System.out.println(noDuplicates(Test2));
        System.out.println(noDuplicates(Test3));
        System.out.println(noDuplicates(Test4));

    }
}
