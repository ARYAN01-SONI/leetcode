class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set= new HashSet<>();
        for(int n: nums) set.add(n);// set k andr sare n  elemt add krenge .. 
        int max=0; 
        for(int n: set){ /// chk krenge ab ki sabhi element
            if(!set.contains(n-1)){ // agr n-1 nhi h .. toh wahi se shuru krenge 
                int curr=1;
                while(set.contains(n+curr)) // mtlb jbtk n+currt element h tb tk hi 
                {
                    curr++;
                }
                max=Math.max(max,curr);
            }
        }
        return max;
        
    }
}