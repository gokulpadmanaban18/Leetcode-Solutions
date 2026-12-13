class Solution {
    public String removeOuterParentheses(String s) {
        int count=0;
        Stack<Character>st=new Stack<>();
       for(int i=0;i<s.length();i++){
        if(s.charAt(i)==')') count--;
        if(count!=0) st.push(s.charAt(i));
        if(s.charAt(i)=='(') count++;
       }
       StringBuilder sb=new StringBuilder();
       for(char ch:st){
        sb.append(ch);
       }
       return sb.toString();
    }
}