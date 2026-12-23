class Solution {

    /**
    constraints: 

    stones.length? (smallest and biggest value)
    stones[i] = smallest and biggest value? 


    naive: 
        stones = [2,7,4,1,8,1]
        picking largest ones 

    optimal: 
        total 23 
            12  11 = 1

            for every total of stones 
            if we can build the half sum of it essentially just that.. dp 

            1. sum and target sum / 2 
            2. dp array of target size 
            3. for(int stone: stones ) {
            for (int i = 0; i < stone; i--) {
            dp = math. max (dp[0], dp[stone -i] + stone)}}
            4. return 2 * dp[target] - sum 
     */



    public int lastStoneWeightII(int[] stones) {
        int sum = Arrays.stream(stones).sum();
        int target = sum / 2; 
        int[] dp = new int[target + 1];

        for(int stone: stones) {
            for(int i = target; i >= stone; i--) {
                dp[i] = Math.max(dp[i], dp[i - stone] + stone);
            }
        }
        
        return sum - 2 * dp[target];
    }
}