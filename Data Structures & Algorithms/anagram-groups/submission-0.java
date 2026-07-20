class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> map=new HashMap<>();

        for(String str :strs){
            char[] ch= str.toCharArray();
            Arrays.sort(ch);
            String key= new String(ch);

            if(map.containsKey(key)){
                map.get(key).add(str);
            }
            else{
                List<String> strList= new ArrayList<>();
                strList.add(str);
                map.put(key,strList);
            }
        }

        result.addAll(map.values());
        return result;
        
    }
}
