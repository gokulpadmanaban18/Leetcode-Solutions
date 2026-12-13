class Solution {
    public int maxProduct(int n) {
        ArrayList<Integer> list=new ArrayList<>();
       while(n>0){
        int rem=n%10;
        list.add(rem);
        n/=10;
       }
       Collections.sort(list);
       int flar=list.get(list.size()-1);
       int slar=list.get(list.size()-2);
       return flar*slar;
    }
}