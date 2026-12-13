class Solution {
    public int firstMissingPositive(int[] nums) {
        int max=0;
        Set<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
            max=Math.max(max,num);
        }
        for(int i=1;i<max;i++){
            if(!set.contains(i)){
                return i;
            }
        }
        return max+1;
    }
}