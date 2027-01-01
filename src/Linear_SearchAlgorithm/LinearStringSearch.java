package Linear_SearchAlgorithm;

import java.util.Arrays;

public class LinearStringSearch {

    static void main(String[] args) {
        String name = "Yukesh Dahal";
        char target = 'a';

//        System.out.println(check(name,target));
        System.out.println(Arrays.toString(name.toCharArray()));
    }
   static boolean check(String name, char target){
       for (int i = 0; i < name.length(); i++) {
           if(name.charAt(i)==target) {
               return true;
           }
       }

       // Using for each loop

//       for (char c: name.toCharArray()) {
//           if(c == target)
//               return true;
//       }

       return false;
   }

}
