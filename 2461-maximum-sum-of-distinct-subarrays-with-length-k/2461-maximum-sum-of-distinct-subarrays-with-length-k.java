class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashSet<Integer>arr =new HashSet<>();
        long sum=0;
        int left=0;
        long maxsum=0;
        for(int right=0;right<nums.length;right++){
            while(arr.contains(nums[right])){
                arr.remove(nums[left]);
                sum-=nums[left];
                left++;
            }
            arr.add(nums[right]);
            sum+=nums[right];
        
        if(right-left+1>k){
            arr.remove(nums[left]);
            sum-=nums[left];
            left++;

        }
        if(right-left+1==k){
            maxsum=Math.max(maxsum,sum);
        }
        }
        return maxsum;
        
    }
}
