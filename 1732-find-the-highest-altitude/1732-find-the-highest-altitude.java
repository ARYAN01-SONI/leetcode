class Solution {
    public int largestAltitude(int[] gain) {
        int height=0;
        int max=0;
        for(int h:gain){
            height+=h;
            max=Math.max(height,max);

        }
        return max;
        

        
    }
}