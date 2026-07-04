class Solution {
    public void reverseString(char[] s) {
        char[] s2=new char[s.length];
        int j =0;
        for(int i =s.length-1;i>=s.length/2;i--){
        char tem=s[i];
        s[i]=s[j];
        s[j]=tem;
        j++;
        }  
       
    }
}