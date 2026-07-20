class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        int len=strs[0].length();
        int end=strs.length-1;
        StringBuilder str= new StringBuilder();
        for(int i=0;i<len;i++){
            if(strs[0].charAt(i)!=strs[end].charAt(i)){
               break;
            }
            str.append(strs[0].charAt(i));
        }
        return str.toString();
    }
}