package Array;

public class ReverseArray {
    static void main(String[] args) {

        int[] arr = {3,5,7,2,76,22,4};
        //System.out.println(arr.length);

        int[] arr1 = new int[arr.length];







            reverse(arr);


    }
    static void reverse(int[] arr){
        int[] arr1 = new int[arr.length];

        for (int i = 0; i < (arr.length); i++) {
            arr1[arr.length-i-1] = arr[i];
        }

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

    }
}
