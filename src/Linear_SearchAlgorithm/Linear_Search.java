package Linear_SearchAlgorithm;
/* Find the target in array using Linear Search Algorithm.
    It's best case time complexity is O(1) for the target in 0th index and worst case time Complexity is
    O(n) for target not found in this array.
*/
public class Linear_Search {
    static void main(String[] args) {
        int[] arr = {3,5,6,2,7,8,9,43,766};
       System.out.println(linearSearch(arr,9));
    }
    static int linearSearch(int[] arr,int target){
        if(arr.length==0){
            return -1;
        }

        for(int i=0;i<arr.length;i++){
            if(target==arr[i]){
                return i;
            }

        }
        return -1;
    }
}
