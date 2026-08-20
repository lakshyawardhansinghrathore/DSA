class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        helper(0, candidates, ans, curr, target);
        return ans;
    }
    private void helper(int i, int[] candidates,List<List<Integer>> ans, List<Integer> curr, int target){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0 || i == candidates.length){
            return;
        }

        curr.add(candidates[i]);
        helper(i, candidates, ans, curr, target - candidates[i]);

        curr.remove(curr.size() - 1);
        helper(i + 1, candidates, ans, curr, target);
    }
}