class Solution {
    public boolean hasDuplicate(int[] nums) {
        // for(int i=0;i<nums.length-1;i++)
        // {
        //     int  cur=nums[i];
        //     for(int j=i+1;j<nums.length;j++)
        //     {
        //         if(cur==nums[j])
        //         {
        //             return true;
        //         }
        //     }
        // }
        // return false;
        

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(map.containsKey(nums[i]))
            {
                return true;
            }
            map.put(nums[i],1);
        }
        return false;
    }
}