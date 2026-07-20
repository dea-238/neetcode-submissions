class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res= new StringBuilder();
        int j=Math.min(word1.length(),word2.length());
        int i=0;
        while(i<j){
            res.append(word1.charAt(i)).append(word2.charAt(i));
            i++;
        }
        if(i<word1.length()){
            while(i<word1.length()) res.append(word1.charAt(i++));
        }
        else{
            while(i<word2.length())res.append(word2.charAt(i++));
        }
        return res.toString();
        
    }
}