class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> groups= new HashMap<>();
        for(String s:strs){
            char[] ch= s.toCharArray();
            Arrays.sort(ch);
            String str=new String(ch);
            if(!groups.containsKey(str)){
                groups.put(str,new ArrayList<>());
            }
            groups.get(str).add(s);
        }
        return new ArrayList<>(groups.values());
    }
}
