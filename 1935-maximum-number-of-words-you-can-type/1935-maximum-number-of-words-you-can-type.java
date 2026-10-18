class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        HashSet<Character> st=new HashSet<>();
        int cnt=0;
        for(char c:brokenLetters.toCharArray()){
            st.add(c);
        }
        String[] arr=text.split(" ");
        for(String w: arr){
            for(char c: w.toCharArray()){
                if(st.contains(c)){
                    cnt++;
                    break;
                }
            }
        }
        return arr.length-cnt;
    }
}