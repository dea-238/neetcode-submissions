class Solution {
    public void sortColors(int[] nums) {
        mergesort(nums,0,nums.length-1);      
    }
    private void mergesort(int[] nums, int l, int r){
        if(l>=r) return;
        int m=(r+l)/2;
        mergesort(nums,l,m);
        mergesort(nums,m+1,r);
        merge(nums,l,m,r);
    }
    private void merge(int[] arr, int l, int m, int r){
        int[] temp=new int[r-l+1];
        int i=l;
        int j=m+1;
        int k=0;

        while(i<=m && j<=r) temp[k++]=arr[i]<arr[j]?arr[i++]:arr[j++];
        while(i<=m) temp[k++]= arr[i++];
        while(j<=r) temp[k++]=arr[j++];

        for(int x=0;x<temp.length;x++){
            arr[x+l]=temp[x];
        }
    }
}