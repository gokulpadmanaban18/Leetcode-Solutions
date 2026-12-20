class Solution {
    public boolean isPalindrome(int x) {
        int original=x;
        long rev=0;
        while(x>0){
            int digit=x%10;
            rev=rev*10+digit;
            x/=10;
        }
        if(original==(int)rev){
            return true;
        }
        else{
            return false;
        }
        
    }
}