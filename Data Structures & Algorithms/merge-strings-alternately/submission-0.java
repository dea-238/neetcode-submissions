class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res= new StringBuilder();
        int i=0;
        int j=Math.max(word1.length(),word2.length());
        while(i<j){
            if(i<word1.length())
            res.append(word1.charAt(i));
            if(i<word2.length())
            res.append(word2.charAt(i));
            i++;
        }
        return res.toString();
    }
}