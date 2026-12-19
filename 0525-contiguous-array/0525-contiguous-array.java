class Solution {
    public int findMaxLength(int[] nums) {
        // int maxlen=0;
        // for(int i=0;i<nums.length;i++){
        //     int count0=0;
        //     int count1=0;
        //     for(int j=i;j<nums.length;j++){
        //         if(nums[j]==0){
        //             count0++;

        //         }
        //         else{
        //             count1++;
        //         }
        //         if(count0==count1){
        //             int len=j-i+1;
        //             maxlen=Math.max(maxlen,len);
        //         }
        //     }
        // }
        // return maxlen;
        
    HashMap<Integer,Integer> arr=new HashMap<>();

    arr.put(0,-1);
    int count=0;
    int maxlen=0;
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