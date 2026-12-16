class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        subsetfunc(nums,ans,0,new ArrayList<>());
        return ans;
    }
    List<Integer> subsetfunc(int nums[],List<List<Integer>> ans,int index,List<Integer> sublist){
        if(!ans.contains(sublist)){
        ans.add(new ArrayList<>(sublist));}
        for(int i=index;i<nums.length;i++){
            //adding current
            sublist.add(nums[i]);
            //recursive call to complete array
            subsetfunc(nums,ans,i+1,sublist);
            //backtracking and removing last element
            sublist.remove(sublist.size()-1);
        }
        return sublist;
    }

}