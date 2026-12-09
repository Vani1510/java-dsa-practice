class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length-1;
        while(n>0){
       for(int i=0;i<nums.length-1;i++){
        if(nums[i]>nums[i+1]){
            int temp=nums[i];
            nums[i]=nums[i+1];
            nums[i+1]=temp;
        }
       }
       n--;
    }}
}