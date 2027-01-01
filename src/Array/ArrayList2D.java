package Array;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayList2D {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<Integer>>  list = new ArrayList<>();

        //Initializing the Array.
        for (int i = 0; i < 4; i++) {
            list.add(new ArrayList<>());
        }


        //Adding elements to the Array
        for (int i = 0; i <4 ; i++) {
            for (int j = 0; j < 4; j++) {
                list.get(i).add(sc.nextInt());
            }
        }

        System.out.println(list);
    }
}
