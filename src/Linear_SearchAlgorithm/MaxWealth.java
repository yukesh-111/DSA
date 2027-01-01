package Linear_SearchAlgorithm;

public class MaxWealth {
    static void main(String[] args) {

        int[][] accounts = new int[][]{{2, 8, 7}, {7, 1, 3}, {1, 9, 5}};
        System.out.println(MaxWealths(accounts));
    }
  static int MaxWealths(int[][] accounts){

        int maxWealth =0;
//int[][] accounts = new int[][]{{2, 8, 7}, {7, 1, 3}, {1, 9, 5}};
      for (int i = 0; i < accounts.length; i++) {
          int Wealth=0;
          for (int j = 0; j < accounts[i].length; j++) {
              Wealth+=accounts[i][j];
          }
          if(Wealth>maxWealth){
              maxWealth=Wealth;

          }
        
      }
        return maxWealth;
    }
}
