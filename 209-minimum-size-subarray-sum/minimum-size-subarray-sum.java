class Solution {
    public int minSubArrayLen(int target, int[] nums) {
      int minLength =Integer.MAX_VALUE;
      int currSum=0;
      int left =0;

        for(int right=0;right<=nums.length-1;right++){
           currSum=currSum+nums[right];

           while(currSum>=target){
             minLength = Math.min(minLength, right-left+1);
             currSum= currSum-nums[left];
             left++;
           }

        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}