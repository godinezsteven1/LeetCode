class Solution {

    /**
    
    
    constraints: 
        nums[i] = 0? smallest and biggest value 
        nums.length < 1? biggest and smallest value 
    
    naive: 
        brute force 
        [100,4,200,1,3,2]
        nums[0] = 100 check nums[0] - 1 and nums[0] + 1 if in [100,4,200,1,3,2] so for inside a for 
    
    optimal 
    
        HashSet 
        [100,4,200,1,3,2]
        add all in 
        Set<Integer> seen = new HashSet<>();
        find end of sequence...  ( if no + 1 exist )
        int max = 0
        for(int num: seen) {
            int count = 1;
            while (seen.contains(num - 1) {
                count++;
                num--;
            }
            max = Math.max(count, max);
        }
    
    
     */

    public int longestConsecutive(int[] nums) {
        if (nums.length < 1) {
            return 0;
        }

        Set<Integer> seen = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            seen.add(nums[i]);
        }

        int max = 0;

        for (int num : seen) {
            int count = 1;

            if (!seen.contains(num + 1)) {
                while (seen.contains(num - 1)) {
                    count++;
                    num--;
                }
            }
            max = Math.max(max, count);
        }

        return max;

    }
}