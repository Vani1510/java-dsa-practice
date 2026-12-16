class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();
        cc(candidates, target, 0, sublist, ans);
        return ans;
    }

    public void cc(int[] candidates, int amount, int start, List<Integer> sublist, List<List<Integer>> ans) {

        if (amount == 0) {
             ans.add(new ArrayList<>(sublist));
            return;
        }
        if (amount < 0) {
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            sublist.add(candidates[i]);
            int rc = amount - candidates[i];
            cc(candidates, rc, i, sublist, ans);
            sublist.remove(sublist.size() - 1);

        }

    }
}