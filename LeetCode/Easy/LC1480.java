package LeetCode.Easy;

public class LC1480 
{
    public int [] runningSum(int nums[])
    {
        int sum[] = new int[nums.length];
        sum[0] = nums[0];

        for(int i=1; i<nums.length; i++)
        {
            sum[i] = nums[i] + sum[i - 1];
        }

        return sum;
    }

    public int [] runSumOptimized(int nums[])
    {
        for(int i=1; i<nums.length; i++)
        {
            nums[i] = nums[i] + nums[i - 1];
        }
        return nums;
    }
}
