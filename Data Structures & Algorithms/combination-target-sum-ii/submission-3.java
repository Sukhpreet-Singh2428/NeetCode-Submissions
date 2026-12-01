class Solution {
    public int lastOccurance(int start, int[] nums, int n, int target){
        int low = start;
        int high = n-1;
        int ans = n;

        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] == target){
                ans = mid;
                low = mid+1;
            }
            else if(nums[mid] < target){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }

        return ans;
    }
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
        func(idx+1, sum, nums, target, ls, ans, n);
        sum -= nums[idx];
        ls.remove(ls.size()-1);
        int x = lastOccurance(idx, nums, n, nums[idx]);
        func(x+1, sum, nums, target, ls, ans, n);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ls = new ArrayList<>();
        func(0, 0, candidates, target, ls, ans, candidates.length);

        return ans;
    }
}
