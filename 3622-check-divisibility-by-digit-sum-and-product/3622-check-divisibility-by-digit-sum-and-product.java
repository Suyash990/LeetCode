class Solution {
    public boolean checkDivisibility(int n) {
      int m=1,dup=n,s=0;
      while(dup>0){
        int temp=dup%10;
        m*=temp;
        s+=temp;
        dup/=10;
      }  
      s+=m;
      return (n%s)==0?true:false;
    }
}