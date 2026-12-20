class Solution {
    public int maxVowels(String s, int k) {
        // hashing nhi lageynge kyuki isme ... vowel repeat krre ho .. 
        int count=0;
        int maxcount=0;
        for(int i=0;i<k;i++){
            char ch =s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                count++;
            }
        }
        maxcount=count;
        for(int right=k;right<s.length();right++){
            char left=s.charAt(right-k);
            if(left=='a' || left=='e' || left=='i' || left=='o' || left=='u'){
                count--;
            }
            char ch=s.charAt(right);
             if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                count++;
            }
            maxcount=Math.max(maxcount,count);

        }
        return maxcount;
        
    }
}