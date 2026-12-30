class Solution {
    public void moveZeroes(int[] nums) {
        int len = nums.length;

        int nonzero=0;
        for(int i=0;i<len;i++){
            if(nums[i]!=0){
                nums[nonzero]=nums[i];
                nonzero++;
            }
        }
        for(int i=nonzero;i<len;i++)nums[i]=0;
    }
}