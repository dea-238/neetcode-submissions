class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder str=new StringBuilder();
        int j=Math.min(word1.length(),word2.length());
        int i=0;
        while(i<j){
            str.append(word1.charAt(i));
            str.append(word2.charAt(i));
            i++;
        }
        while(i<word1.length()) str.append(word1.charAt(i++));
        while(i<word2.length()) str.append(word2.charAt(i++));
     return str.toString();
    }
   
}