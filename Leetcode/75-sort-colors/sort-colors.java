class Solution {
    public void sortColors(int[] nums) {
        int x=0, y=nums.length-1;
        for(int i=0;i<=y;i++){
            if(nums[i]==0){
                int ans = nums[x];
                nums[x]=0;
                nums[i]=ans;
                x++;
            }
            else if(nums[i]==2){
                int ans=nums[y];
                nums[y]=2;
                nums[i]=ans;
                y--;
                i--;
            }
        }
    }
}