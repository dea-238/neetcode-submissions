class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder word=new StringBuilder();
        Arrays.sort(strs);
        String s=strs[0];
        String t=strs[strs.length-1];
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=t.charAt(i)){
                break;
            }
            word.append(s.charAt(i));
        }
        return word.toString();
    }
}