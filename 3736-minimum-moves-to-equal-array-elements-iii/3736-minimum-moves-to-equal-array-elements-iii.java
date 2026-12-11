class Solution {
    public int minMoves(int[] nums) {
        int lar=nums[0];
        int count=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>lar){
                lar=nums[i];
            }
        }
        for(int j=0;j<nums.length;j++){
           while(nums[j]!=lar){
            nums[j]++;
            count++;
           }
        }
        return count;
    }
}