class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder str= new StringBuilder();
        char i= word1.charAt(0);
        char j=word2.charAt(0);
        int l=0, r=0;
        while(l<word1.length() || r<word2.length()){
            if(l<word1.length())
            str.append(word1.charAt(l++));
            if(r<word2.length())
            str.append(word2.charAt(r++));
        }   
        return str.toString();     
    }
}