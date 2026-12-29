class Solution {

    /**
    
    constraints: 
        s ever be emtpy?
        numbers? special char? letters? 
        shortest and longest string given?
    
    naive: 
        s = "abcabcbb"
    
        brute force 'a' is there another a? where is other a? get length between a's and you know answer so far cant be bigger then that * every letter of s 
    
    optimal: 
        sliding window with hashset 
    
       int max = 0;
       int left = 0; 
    
       HashSet<Character> seen = new HashSet<>();
    
       for(int right = 0; right < s.length(); right++) {
            while (seen.contains(s.charAt(right))) {
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
       }
    
       return max; 
        
    
    
     */
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int left = 0;

        HashSet<Character> seen = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            while (seen.contains(s.charAt(right))) {
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
        }

        return max;

    }
}