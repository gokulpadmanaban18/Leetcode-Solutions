class Solution {
    public boolean canAliceWin(int n) {
        boolean alice=false;
        boolean bob=false;
        int k=10;
        int org=n;
        while(org>=0){
            if(org>=k && org!=0){
                alice=true;
                org-=k;
                k--;
            }
            else{
                alice=false;
                break;
            }
            if(org>=k && org!=0){
                bob=true;
                org-=k;
                k--;
            }
            else{
                bob=false;
                break;
            }
        }
        return alice;
    }
}