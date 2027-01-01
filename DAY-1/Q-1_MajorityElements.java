MAJORITY ELEMENTS
   // BRUTE FORCE APPROCH
    class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=0;
        for( i=0;i<n;i++){
           int count=0;
            for( j=0;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
                if(count>n/2){
                 return nums[i];
                }
   
          }
            
        } return -1;
    }
}

//BOYER MOORE VOTING ALGORITHM
class Solution {
    public int majorityElement(int[] nums) {
         int n=nums.length;
         int count=0;
         int i=0;
         for(int num:nums){
            if(count==0){
                i=num;
            }
         if(num==i){
            count++;
         }
         else{
            count--;
         }

         }   
         return i;
    }

  }
