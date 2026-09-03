class Solution {
    public boolean uniformArray(int[] nums) {
        int min = Integer.MAX_VALUE;
        for(int i:nums){
            if(i%2 == 1){
                min=Math.min(min,i);
            } 
        }
        if(min==Integer.MAX_VALUE) return true;
        for(int i:nums){
            if(i<=min && i%2 == 0) return false;
        }
        return true;
    }
}