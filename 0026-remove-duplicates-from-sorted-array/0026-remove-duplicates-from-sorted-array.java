class Solution {
    public int removeDuplicates(int[] nums) {
        int count=1;
        int i=1;
        int p=0;
        while(i<nums.length){
            if(nums[p]==nums[i]){
                i++;
            }
            else{
                nums[p+1]=nums[i];
                count++;
                p++;
            }
        }
        return count;
    }
}