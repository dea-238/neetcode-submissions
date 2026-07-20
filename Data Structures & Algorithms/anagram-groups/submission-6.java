class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> res= new HashMap<>();
        for(String s:strs){
            char[] ch=s.toCharArray();
            Arrays.sort(ch);
            String str= new String(ch);
            if(!res.containsKey(str)){
                res.put(str,new ArrayList<>());
            }
            res.get(str).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
