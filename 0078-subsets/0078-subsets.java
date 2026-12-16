class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        subsetfunc(nums,ans,0,new ArrayList<>());
        return ans;
    }
    List<Integer> subsetfunc(int nums[],List<List<Integer>> ans,int index,List<Integer> sublist){
        ans.add(new ArrayList<>(sublist));
        for(int i=index;i<nums.length;i++){
            sublist.add(nums[i]);
            subsetfunc(nums,ans,i+1,sublist);
            sublist.remove(sublist.size()-1);
        }
        return sublist;
    }

}