

package LeetCode.Easy;

import java.util.HashMap;

public class LC242 
{
    public boolean isAnagram(String s, String t)
    {
        if(s == null || t == null)
        {
            return false;
        }

        if(s.length() != t.length())
        {
            return false;
        }

        boolean result = true;

        HashMap<Character, Integer> s1Map = new HashMap<>();

        for(int i=0; i<s.length(); i++)
        {
            Character ch = s.charAt(i);
            if(s1Map.containsKey(ch))
            {
                int currCount = s1Map.get(ch);
                currCount++;
                s1Map.put(ch, currCount);
            }
            else
            {
                s1Map.put(ch, 1);
            }
        }

        for(int i=0; i<t.length(); i++)
        {
            Character ch = t.charAt(i);
            if(s1Map.containsKey(ch))
            {
                int count = s1Map.get(ch);
                count--;
                s1Map.put(ch, count);
            }
            else
            {
                result = false;
                break;
            }
        }

        if(result)
        {
            for(Character ch : s1Map.keySet())
            {
                if(s1Map.get(ch) != 0)
                {
                    result = false;
                    break;
                }
            }
        }

        return result;
    }
}
