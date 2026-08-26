class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int left=0,ans=0,max=0;
        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
                ans+=nums[i];
            }else{
                while(set.contains(nums[i])){
                    set.remove(nums[left]);
                    ans-=nums[left];
                    left++;
                }
                set.add(nums[i]);
                ans+=nums[i];
            }
            max=Math.max(ans,max);
        }
        return max;
    }
}