package Array;
import java.util.Scanner;



public class Max {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = {1,4,63,2,8,44,99,2};

        System.out.println(max(arr));

    }
    static int max(int[] arr) {
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max = arr[i];
            }
        }
    return max;
    }
}

