class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character,Integer>vowelmap=new HashMap<>();
        HashMap<Character,Integer>consonantmap=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
               vowelmap.put(s.charAt(i),vowelmap.getOrDefault(s.charAt(i), 0) + 1);
            }
            else{
                consonantmap.put(s.charAt(i),consonantmap.getOrDefault(s.charAt(i),0)+1);
            }
        }
        int max1=0;
        int max2=0;
        for(char num:vowelmap.keySet()){
            if(vowelmap.get(num)>max1){
                max1=vowelmap.get(num);
            }
        }
        for(char g:consonantmap.keySet()){
            if(consonantmap.get(g)>max2){
                max2=consonantmap.get(g);
            }
        }
        return max1+max2;
    }
}