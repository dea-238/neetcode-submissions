class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return nums;      
    }
    private void mergesort(int[] nums, int l, int r){
        if (l>=r) return;
            int mid=(r+l)/2;
            mergesort(nums,l,mid);
            mergesort(nums,mid+1,r);
            merge(nums,l,mid,r);
    }
    
    private void merge(int[] nums, int l, int mid, int r){
        int[] temp=new int[r-l+1];
        int i=l;
        int j=mid+1;
        int k=0;

        while(i<=mid && j<=r){
            temp[k++]=nums[i]<nums[j]?nums[i++]:nums[j++];
        }
        while(i<=mid) temp[k++]=nums[i++];
        while(j<=r) temp[k++]=nums[j++];

        for(int x=0;x<temp.length;x++){
            nums[x+l]=temp[x];
        }
    }
}
