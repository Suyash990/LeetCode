class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> set=new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int i=k;
        while(true){
            if(i%k==0 && !set.contains(i)){

                return i;
            }i++;
        }
    }
}