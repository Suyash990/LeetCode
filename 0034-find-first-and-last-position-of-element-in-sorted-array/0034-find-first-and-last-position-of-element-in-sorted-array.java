class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findBound(nums, target, true);
        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    public int findBound(int[] nums, int target, boolean isFirst) {
        int st = 0, en = nums.length - 1, ans = -1;
        while (st <= en) {
            int mid = st + (en - st) / 2;
            if (nums[mid] == target) {
                ans = mid;
                if (isFirst) {
                    en = mid - 1;
                } else {
                    st = mid + 1; 
                }
            } else if (nums[mid] < target) {
                st = mid + 1;
            } else {
                en = mid - 1;
            }
        }
        return ans;
    }
}
