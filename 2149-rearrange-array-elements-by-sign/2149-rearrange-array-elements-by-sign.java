class Solution {
    public int[] rearrangeArray(int[] nums) {

        int[] arr = new int[nums.length];

        int poscount = 0;
        int negcount = 0;

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] > 0) {
                poscount++;
            }
            else {
                negcount++;
            }
        }

        int[] posarr = new int[poscount];
        int[] negarr = new int[negcount];

        int count1 = 0, count2 = 0;

        for(int j = 0; j < nums.length; j++) {
            if(nums[j] > 0) {
                posarr[count1] = nums[j];
                count1++;
            }
            else {
                negarr[count2] = nums[j];
                count2++;
            }
        }

        int p = 0, n = 0;

        for(int l = 0; l < nums.length; l += 2) {
            arr[l] = posarr[p];
            arr[l + 1] = negarr[n];

            p++;
            n++;
        }

        return arr;
    }
}