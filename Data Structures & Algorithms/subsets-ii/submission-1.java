class Solution {
    public int last(int start, int[] nums, int n, int target){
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
    public void func(int idx, int[] nums, List<Integer> ls, List<List<Integer>> ans, int n){
        if(idx>n) return;
        if(idx==n){
            ans.add(new ArrayList<>(ls));
            return;
        }

        ls.add(nums[idx]);
        func(idx+1, nums, ls, ans, n);
        ls.remove(ls.size()-1);
        int x = last(idx, nums, n, nums[idx]);
        func(x+1, nums, ls, ans, n);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ls = new ArrayList<>();

        func(0, nums, ls, ans, n);

        return ans;
    }
}
