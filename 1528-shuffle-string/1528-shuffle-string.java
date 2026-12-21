class Solution {
    public String restoreString(String s, int[] indices) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<indices.length;i++){
            int count=0;
            for(int j=0;j<indices.length;j++){
                if(indices[j]!=i){
                    count++;
                }
                else{
                    break;
                }
            }
            sb.append(s.charAt(count));
        }
        return sb.toString();
    }
}