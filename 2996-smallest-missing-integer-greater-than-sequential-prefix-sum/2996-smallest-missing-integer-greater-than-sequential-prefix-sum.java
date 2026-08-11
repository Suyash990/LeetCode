class Solution {
    public int missingInteger(int[] nums) {
      int sum=nums[0];
      Set<Integer> seen = new HashSet<>();
      for(int i=1;i<nums.length;i++){
        if((nums[i-1]+1)==nums[i]){
            sum+=nums[i];
        }else{
            break;
        }
      }
      for(int n:nums){
        seen.add(n);
      }
      while(seen.contains(sum)){ 
        sum++;}
        
      return sum;  
    }
}