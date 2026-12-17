class Solution {
    public boolean hasDuplicate(int[] nums) {
        for(int i=0;i<nums.length-1;i++)
        {
            int  cur=nums[i];
            for(int j=i+1;j<nums.length;j++)
            {
                if(cur==nums[j])
                {
                    return true;
                }
            }
        }
        return false;
        
    }
}