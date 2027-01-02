class Solution {

    /**

    constraints: 
        strs.length < 1? 
        strs[i] = actual english word? santize inputs non english lexis stuff /?Z!@#() upper lowercase? 

    naive; 
        ["eat","tea","tan","ate","nat","bat"]
        strs[i] = create all possible combinations of strs[i]; and then we are going to run another check if thsoe combinations exist in input and if they do create them as a list and append them somewhere 

        bring those appends together and solution created O(n^2)

    optimal; 
        hasmap< alphabetic version, list of words that fall into said category > 

        eat -> aet 
        tea -> aet 
        tan -> ant 
        ate -> aet 
        nat -> ant 
        bat -> abt 

        [aet]={eat, tea, ate,}
        [aet]={tan, nat}
        [abt]={bat}

        HashMap<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++) {
            char[] word = strs[i].toCharArray();
            Arrays.sort(word)
            String sorted = new String(word);
            if (!map.containskey(sorted)) {
                map.put(sorted, new ArrayList<String>());
            }
            map.get(sorted).add(strs[i]);
        }

        return new ArrayList<>(map.values());
    
    
     */
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++) {
            char[] word = strs[i].toCharArray();
            Arrays.sort(word);
            String sorted = new String(word);
            if (!map.containsKey(sorted)) {
                map.put(sorted, new ArrayList<String>());
            }
            map.get(sorted).add(strs[i]);
        }

        return new ArrayList<>(map.values());
        
    }
}