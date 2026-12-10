class Solution {
    public int longestConsecutive(int[] nums) {
       if(nums.length==0){
        return 0;
       }
        int max=1;
        
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
            }
            for(int it:set){
            if(!set.contains(it-1)){
                int current=it;
              int length=1;
               while(set.contains(current+1)){
                current++;
                length++;
               }
            
            
            

            
            max=Math.max(max,length);
            }}
        return max;
    }
}