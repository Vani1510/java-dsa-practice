class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        subsetfunc(nums, ans, 0, new ArrayList<>());
        return ans;
    }

    private void subsetfunc(int[] nums, List<List<Integer>> ans, int index, List<Integer> sublist) {
        ans.add(new ArrayList<>(sublist));

        for (int i = index; i < nums.length; i++) {
            // Skip duplicate elements at the same tree level
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }
            sublist.add(nums[i]);
            subsetfunc(nums, ans, i + 1, sublist);
            sublist.remove(sublist.size() - 1);
        }
    }
}