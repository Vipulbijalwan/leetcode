class Solution {
    public int removeDuplicates(int[] nums) {
    
    int p=0;
    int count=1;
    for(int i=1;i<nums.length;i++){
        if(nums[p]== nums[i] && count < 2){
            p++;
             nums[p]=nums[i];
            count++;
           
        }
        else if(nums[p]!=nums[i]){
            p++;
            nums[p] = nums[i];
            count=1;
            
        }   }    
    return p+1;
    }

}