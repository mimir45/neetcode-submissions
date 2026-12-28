class Solution {
    public boolean isAnagram(String s, String t) {
        int sizeS = s.length();
        int sizeT = t.length();
        
        if (sizeS!= sizeT) return false;

        int[] characters = new int[26];
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        for(char ch : sChar){
            int index = ch - 'a';
            characters[index]++;
        }

        for(char ch :tChar){
            int index = ch - 'a';
            characters[index]--;
            if (characters[index]<0) return false;

        }
    return true;

    }
}
