class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
      int count=0;
      int[] arr=new int[nums.length];
      for(int i=0;i<nums.length;i++){
        if(nums[i]<pivot){
            arr[count]=nums[i];
            count++;
        }
      }
      for(int j=0;j<nums.length;j++){
        if(nums[j]==pivot){
            arr[count]=nums[j];
            count++;
        }
      }
      for(int k=0;k<nums.length;k++){
        if(nums[k]>pivot){
            arr[count]=nums[k];
            count++;
        }
      }
      return arr;
    }
}