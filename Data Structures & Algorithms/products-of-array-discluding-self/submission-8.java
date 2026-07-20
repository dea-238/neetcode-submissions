class Solution {
    public int[] productExceptSelf(int[] nums) {
        int res[]=new int[nums.length];
        res[0]=1;
        for(int i=1;i<nums.length;i++){
            res[i]=res[i-1]*nums[i-1];
        }
        int pstfix=1;
        for(int i=res.length-1;i>=0;i--){
            res[i]*=pstfix;
            pstfix*=nums[i];
        }
        return res;
        
    }
}  
