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
//COUNTER APPROACH
class Solution {
    public void sortZeroOneTwo(int[] nums) {
     int nozero=0;
     int noone=0;
     int notwo=0;
     for(int value:nums){
        if(value==0){
            nozero++;
        }
        else if(value==1){
            noone++;
        }
        else{
            notwo++;
        }
     }
     int index=0;
     for(int i=0;i<nozero;i++){
        nums[index]=0;
        index++;
     }
     for(int i=0;i<noone;i++){
        nums[index]=1;
        index++;
     }
     for(int i=0;i<notwo;i++){
        nums[index]=2;
        index++;
     }
    }
}
