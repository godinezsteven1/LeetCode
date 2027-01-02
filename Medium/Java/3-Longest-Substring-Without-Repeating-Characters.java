class Solution {

    /**

    constraints: 
        only letters? or will i see numbers? special characters x y z 
        aka do i need to sanitize my input and regex anything thats not in the english lexis 

        smallest and largest length of s.length()

    naive: 
        "abcabcbb"
        brute force 
        if we see a when is the next time we see an a and just use that as the max 
        ex 
        s.charAt(0) = a next a is at s.charAt(3) 
        right - left = 3

    optimal: 
        sliding window + hashSet 

        int max = 0;
        int left = 0; 
        Set<String> seen = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            while(seen.contains(s.charAt(right))) {
                seen.remove(left);
                left++;
            }
            max = Math.max(max, right - left + 1)  // abc abcbb left = 0 right = 2 
            seen.add(s.charAt(right));
        }

        return max;

    
    
     */

    public int lengthOfLongestSubstring(String s) {
        if (s.length() < 1) {
            return 0;
        }

        int max = 0;
        int left = 0;
        Set<Character> seen = new HashSet<>();
     /**
     

     "abcabcbb"
     
      */

        for(int right = 0; right < s.length(); right++) {
            // set: ,b,c,a 
            // left = 1; 
            // right = 3
            while(seen.contains(s.charAt(right))) { // a
                seen.remove(s.charAt(left)); // seen.remove(s.charAt(left));
                left++;
            }
            seen.add(s.charAt(right));
            max = Math.max(max, right - left + 1); 
        }

        return max;
    }
}