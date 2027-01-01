package Linear_SearchAlgorithm;

import java.util.Arrays;

public class SearchIn2DArray {
    public static void main(String args[]){

        int[][] arr = {
                {8,5,6},
                {6,4,5},
                {8,9,5}
        };

        int target = 4;

        System.out.println(Arrays.toString(search2D(arr,target)));
//        System.out.println(Search(arr,target));

    }

    static boolean Search(int[][] arr, int target){
        for(int i=0;i< arr.length;i++){
            for (int j = 0; j < arr[i].length; j++) {
                if(target==arr[i][j]){
                    return true;
                }
            }
        }

//        for (int[] ints : arr) {
//            for (int anInt : ints) {
//                if (target == anInt) {
//                    return true;
//                }
//            }
//        }
        return false;
    }

    static int[] search2D(int [][] arr, int target){
//        for (int i:arr) {
//            for (int j : i) {
//                if(arr[i][j]==target){
//                    return new int[] {i,j};
//                }
//            }
//
//        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if(arr[i][j]==target){
                    return new int[]{i,j};
                }

            }

        }
        return new int[]{-1,-1};
    }
}
