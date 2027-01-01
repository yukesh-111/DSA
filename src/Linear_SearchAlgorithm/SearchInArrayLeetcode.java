package Linear_SearchAlgorithm;

public class SearchInArrayLeetcode {
    static void main(String[] args) {
        int[] nums = {437,315,322,431,686,264,442};
        System.out.println(findNumbers1(nums));
    }
    public static int findNumbers(int[] nums) {
        int count = 0;
        int evenCount = 0;

        for(int i=0;i<nums.length;i++){

            int num = nums[i];


            while(num>0){
                num=num/10;
                count++;
            }

            if(count%2==0){
                evenCount++;

            }
            count=0;
//            String str = "yukesh";
//
//            if(nums[i].%2==0){
//                count++;
//            }
        }
        return evenCount;
    }

    // Optimized code

    static int findNumbers1(int[] nums) {
    int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int num= (int) Math.log10(nums[i])+1;

            if(num%2==0){
                count++;
            }

        }

        return count;
    }
}
