class Solution {
    public int findMaxLength(int[] nums) {
        //loginc h ki .. hm na haskamp bneyge thike fir uske andr phele 0 ka count minus kr denge . fir 1 ka count kr denge .. or hmne 0,-1 is liye liya kyuki agr sirf 2 hi elemt huetoh m aches edekh nih pyenge ki kitne range h .. bhi 
        HashMap<Integer,Integer> arr= new HashMap<>();
        arr.put(0,-1);
        int maxlen=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                count--;
            }
            else{
                count++;
            }
            if(arr.containsKey(count)){
                int len=i-arr.get(count);
                maxlen=Math.max(maxlen,len);
            }
            else{
                arr.put(count,i);
            }
        }
        return maxlen;
        
    }
}