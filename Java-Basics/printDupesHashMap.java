import java.util.HashMap;

public class printDupesHashMap 
{
    public void printDupes(int nums[])
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++)
        {
            if(map.containsKey(nums[i]))
            {
                int j = map.get(nums[i]);
                map.put(nums[i], j + 1);
            }
            else
            {
                map.put(nums[i], 1);
            }
        }
        System.out.println(map);
    }
}
