//sort an array of 0's, 1's and 2's
//SHORT CUT
class Solution {
    public void sortZeroOneTwo(int[] nums) {
        Arrays.sort(nums);
    }
}

// BRUTE FORCE
class Solution {
    public void sortZeroOneTwo(int[] nums) {
        for(int j=0;j<nums.length;j++){
      for(int i=0;i<nums.length-1;i++){
        if(nums[i]>nums[i+1]){
            int temp=nums[i];
            nums[i]=nums[i+1];
            nums[i+1]=temp;
         }
      }
        }
    }
}
