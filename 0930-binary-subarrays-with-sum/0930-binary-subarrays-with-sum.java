class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == goal) {
                    count++;
                } else if (sum > goal) {
                    break; // kyunki array mein sirf 0 aur 1 hain, sum ab kam nahi hoga
                }
            }
        }

        return count;
    }
}