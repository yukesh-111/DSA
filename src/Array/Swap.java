package Array;

import java.util.ArrayList;
import java.util.Scanner;

public class Swap {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

//        for (int i:
//             list1) {
//            list1.add(sc.nextInt());
//        }
//
//        for (int i:
//             list2) {
//            list2.add(sc.nextInt());
//        }

        for (int i = 0; i < 4; i++) {
            list1.add(i,sc.nextInt());
        }
        for (int i = 0; i < 4; i++) {
            list2.add(i,sc.nextInt());
        }
            /// Printing lists after taking input.
        System.out.println("List1:  " + list1);
        System.out.println("List2:  "+list2);

            // Creating new List temp
        ArrayList<Integer> temp = new ArrayList<>();
        System.out.println(temp);

        // adding all elements of one array to another one and removing elements from that old array.
        temp.addAll(list1);
        list1.clear();          // also we can use:  list1.removeAll(temp);
        System.out.println(temp);
        list1.addAll(list2);

        list2.clear();          // Also we can use this instead: list2.removeAll(list1);
        list2.addAll(temp);

        // Printing all elements from each lists.
        System.out.println("List1: " + list1);
        System.out.println("List2: "+list2);
        System.out.println("Temp:  "+temp);
    }
}
