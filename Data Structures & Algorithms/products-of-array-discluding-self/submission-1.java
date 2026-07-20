class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len=nums.length;
        int[] res= new int[len];

        res[0]=1;
        for(int n=1;n<len;n++){
            res[n]=res[n-1]*nums[n-1];
        }
        int postfix=1;
        for(int i=nums.length-1; i>=0; i--){
            res[i]*=postfix;
            postfix*=nums[i];
        }
        return res;
    }
}  
