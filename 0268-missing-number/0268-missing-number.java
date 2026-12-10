class Solution {
    public int missingNumber(int[] nums) {
        int arr[]=new int[nums.length+1];
        int n=nums.length;
        for(int i=0;i<n;i++){
            arr[nums[i]]=nums[i];
        }
        for(int i=0;i<=n;i++){
            if(arr[i]!=i){
                return i;
            }
        }
        return 0;
    }
}