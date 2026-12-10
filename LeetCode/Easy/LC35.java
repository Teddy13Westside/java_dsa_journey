package LeetCode.Easy;

public class LC35 
{
    public int getTargetPosition(int nums[], int target)
    {
        int index = -1;

        if(target <= nums[0])
        {
            index = 0;
        }
        else if(target >= nums[nums.length-1])
        {
            index = nums.length;
        }
        else
        {
            for(int i=0; i<nums.length; i++)
            {
                if(nums[i] == target)
                {
                    index = i;
                    break;
                }
                else if(target < nums[i])
                {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }
}
