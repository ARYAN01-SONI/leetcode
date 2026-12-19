class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int maxone=0;
        int sum=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                sum++;
            }
            while(sum>k){
                if(nums[left]==0){
                    sum--;
                }
                left++;
            }
            int len=right-left+1;
            maxone=Math.max(maxone,len);
        }
        return maxone;
        
    }
}