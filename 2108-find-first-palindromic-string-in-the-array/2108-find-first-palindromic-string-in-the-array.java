class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            StringBuilder a=new StringBuilder(words[i]);
            a.reverse();
            if(a.toString().equals(words[i])){
                return a.toString();
            }
        }
        return "";
    }
}