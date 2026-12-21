class Solution {
    public int prefixCount(String[] words, String pref) {
        int count=0;
        boolean flag=false;
        for(int i=0;i<words.length;i++){
            if(words[i].length()<pref.length()){
                continue;
            }
            flag=true;
            for(int j=0;j<pref.length();j++){
                if(words[i].charAt(j)!=pref.charAt(j)){
                    flag=false;
                    break;
                }
            }
            if(flag){
                count++;
            }
        }
        return count;
    }
}