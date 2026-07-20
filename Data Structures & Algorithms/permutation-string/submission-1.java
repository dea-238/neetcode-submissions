class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length()<s1.length()) return false;

        int store1[]= new int[26];
        int store2[]= new int[26];

        for(int i=0;i<s1.length();i++){
            store1[s1.charAt(i)-'a']++;
            store2[s2.charAt(i)-'a']++;
        }
        int matches=0;
        for(int i=0;i<26;i++){
            if ( store1[i]==store2[i] ){
                matches++;
            }
        }
        int i=0;
        for(int j=s1.length();j<s2.length();j++){
            if(matches==26) return true;

            int idx=s2.charAt(j)-'a';
            store2[idx]++;
            if(store1[idx]==store2[idx]) matches++;
            else if(store1[idx]+1==store2[idx]) matches--;

            idx=s2.charAt(i)-'a';
            store2[idx]--;
            if(store1[idx]==store2[idx]) matches++;
            else if(store1[idx]-1==store2[idx]) matches--;

            i++;
        }
        return matches==26;
    }
}
