class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int i=0;
        int j=people.length-1;
        int boats=0;
        while(i<=j){
            int remain=limit-people[j--];
            boats++;
            if(i<=j && people[i]<=remain){
                i++;
            }
        }
        return boats;
    }
}