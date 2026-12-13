class Solution {
    public int maxProduct(int n) {
        int largest = 0;
        int secondLargest = 0;
        int res = 1;
        List <Integer> list = new ArrayList<>();
        while(n>0)
        {
            int rem = n%10;
            list.add(rem);
            n = n/10;
        }
        Collections.sort(list);
        largest = list.get(list.size()-1);
        secondLargest = list.get(list.size()-2);
        res = largest*secondLargest;
        return res;
    }
} 