class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return nums;  
    }
    public static void mergesort(int[] nums, int left, int right){
        if(left<right){
            int mid=(right+left)/2;
            mergesort(nums,left,mid);
            mergesort(nums,mid+1,right);
            merge(nums,left,mid,right);
        }
    }
    public static void merge(int[] arr, int left, int mid, int right){
        int[] temp=new int[right-left+1];
        int i=left;
        int j=mid+1;
        int k=0;

        while(i<=mid && j<=right){
            temp[k++]=arr[i]<arr[j]?arr[i++]:arr[j++];
        }
        while(i<=mid) temp[k++]=arr[i++];
        while(j<=right) temp[k++]=arr[j++];

        for(int m=0;m<temp.length;m++){
            arr[left+m]=temp[m];
        }
    }
}