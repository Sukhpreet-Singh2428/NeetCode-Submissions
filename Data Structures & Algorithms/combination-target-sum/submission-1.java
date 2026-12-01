class Solution {
    public void func(int idx, int sum, int[] nums, int target, List<Integer> ls, List<List<Integer>> ans, int n){
        if(sum==target){
            ans.add(new ArrayList<>(ls));
            return;
        }
        if(idx==n){
            if(sum==target){
                ans.add(new ArrayList<>(ls));
            }
            return;
        }
        if(sum > target){
            return;
        }

        sum += nums[idx];
        ls.add(nums[idx]);
        func(idx, sum, nums, target, ls, ans, n);
        sum -= nums[idx];
        ls.remove(ls.size()-1);
        func(idx+1, sum, nums, target, ls, ans, n);
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ls = new ArrayList<>();
        func(0, 0, nums, target, ls, ans, nums.length);

        return ans;
    }
}
