class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder a=new StringBuilder();
        StringBuilder f=new StringBuilder();
        for(int i=0;i<word1.length;i++){
            a.append(word1[i]);
        }
        for(int j=0;j<word2.length;j++){
            f.append(word2[j]);
        }
        return a.toString().equals(f.toString());
    }
}