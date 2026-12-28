class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        // herfleri hesabla
        // key yarat
        // append ele 

        for(String s : strs){
                char [] ch = s.toCharArray(); 
                int [] bucket = new int[26];
            for(char c : ch ){
                bucket[c-'a']++;
            }
            String key = Arrays.toString(bucket);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);

        }
      return new ArrayList<>(map.values());
        
    }
}
