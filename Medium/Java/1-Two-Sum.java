class Solution {



    /**
    [3,2,4]

    target = 6

    i = 2 
    complement = 6 - 4 = 2
    map {3=0, 2=1, }
    
    
    
     */
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int complement = 0; 
        for(int i = 0; i < nums.length; i++) {
            complement = target - nums[i];
            if (map.containsKey(complement)
            && map.get(complement) != i) {
                return new int[] {map.get(complement), i};
            }
            map.put(nums[i], i);
        }

        return new int[] {0,0};
    }
}