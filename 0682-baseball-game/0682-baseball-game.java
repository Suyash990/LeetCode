class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st=new Stack<>();
        int n=0;
        for(int i=0;i<op.length;i++){
            if(op[i].equals("+")){
                int a=st.pop();
                int b=st.peek();
                st.push(a);
                st.push(a+b);
            }else if(op[i].equals("D")){
                st.push(st.peek()*2);
            }else if(op[i].equals("C")){
                st.pop();
            }else{
                st.push(Integer.parseInt(op[i]));
            }
        }
        while(!st.isEmpty()){
            n+=st.pop();
        }
        return n;
    }

}