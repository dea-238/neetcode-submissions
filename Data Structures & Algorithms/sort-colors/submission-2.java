class Solution {
    public void sortColors(int[] nums) {
        mergesort(nums,0,nums.length-1);    
    }
    public static void mergesort(int[] nums, int left, int right){
        if(left<right){
            int mid=(left+right)/2;
            mergesort(nums,left,mid);
            mergesort(nums,mid+1,right);
            merge(nums,left,mid,right);
        }
    }
    public static void merge(int[] arr, int l, int m, int r){
        int[] temp= new int[r-l+1];
        int i=l;
        int j=m+1;
        int k=0;
        while(i<=m && j<=r) temp[k++]=arr[i]<arr[j]?arr[i++]:arr[j++];
        while(i<=m) temp[k++]= arr[i++];
        while(j<=r) temp[k++]=arr[j++];

        for(int x=0;x<temp.length;x++){
            arr[l+x]=temp[x];
        }
    }
}