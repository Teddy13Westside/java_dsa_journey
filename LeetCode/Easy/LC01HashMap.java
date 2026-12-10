package LeetCode.Easy;
import java.util.HashMap;

public class LC01HashMap 
{
    public int[] twoSums(int nums[], int target)
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++)
        {
            int difference = target - nums[i];

            if(map.containsKey(difference))
            {
                int j = map.get(difference);
                return new int[] {i, j};
            }

            map.put(nums[i], i);
        }
        return new int[] {};
    }
}
