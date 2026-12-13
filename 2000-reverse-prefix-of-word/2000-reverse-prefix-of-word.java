class Solution {
    public String reversePrefix(String word, char ch) {
        int count=0;
        Stack<Character> st=new Stack<>();
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)!=ch){
                count++;
            }
            else{
                break;
            }
        }
        if(count==word.length()){
            return word;
        }
        for(int j=count;j>=0;j--){
            st.push(word.charAt(j));
        }
        for(int k=count+1;k<word.length();k++){
            st.push(word.charAt(k));
        }
        StringBuilder t=new StringBuilder();
        for(char r:st){
            t.append(r);
        }
        return t.toString();
    }
}