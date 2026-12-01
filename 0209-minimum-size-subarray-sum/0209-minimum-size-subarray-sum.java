class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0;
        int j =i;
        int m =Integer.MAX_VALUE;
        int sum=0;
        while(j<nums.length){
             sum = sum+nums[j];
            
            while(sum>=target){
               int n= (j-i)+1;
               m=Math.min(m,n);
                sum=sum-nums[i];
                i++;
            }
           
                j++;
            
        }
        if(m==Integer.MAX_VALUE)
        return 0;
        return m;
    }
}