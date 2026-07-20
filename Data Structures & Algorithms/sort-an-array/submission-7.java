class Solution {
    public int[] sortArray(int[] nums) {
        int len=nums.length;
        mergesort(nums,0,len-1);
        return nums;   
    }
    public void mergesort(int[] nums, int l, int r){
        if(l<r){
            int mid=l+(r-l)/2;
            mergesort(nums,l,mid);
            mergesort(nums,mid+1,r);
            merge(nums,l,mid,r);
        }
    }
    public void merge(int[] nums, int l, int mid, int r){
        int[] temp= new int[r-l+1];
        int i=l;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=r){
            temp[k++]=(nums[i]<nums[j])?nums[i++]:nums[j++];
        }
        while(i<=mid){
            temp[k++]=nums[i++];
        }
        while(j<=r){
            temp[k++]=nums[j++];
        }
        for(int m=0; m<temp.length;m++){
            nums[l+m]=temp[m];
        }
    }
}