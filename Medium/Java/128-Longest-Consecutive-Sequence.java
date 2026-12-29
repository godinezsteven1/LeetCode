class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int num: nums) {
            set.add(num);
        }

        int max = 0; 

        for(int num: set) {
            if (!set.contains(num - 1)) {
                int currCount = 1;
                while (set.contains(num + 1)) {
                    currCount++; 
                    num++;
                }

                max = Math.max(max, currCount);
            }
        }

        return max;
        
    }
}