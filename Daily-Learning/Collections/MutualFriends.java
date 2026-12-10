import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class MutualFriends
{
    static ArrayList<String> getMutualFriendsSlow(ArrayList<String> friendList1, ArrayList<String> friendList2)
    {
        ArrayList<String> mutuals = new ArrayList<>();
        
        for(int i=0; i<friendList1.size(); i++)
        {
            String name1 = friendList1.get(i);
            for(int j=0; j<friendList2.size(); j++)
            {
                String name2 = friendList2.get(j);
                if(name1.equalsIgnoreCase(name2))
                {
                    mutuals.add(name2);
                }
            }
        }
         
        return mutuals;
    }

    static ArrayList<String> getMutualFriendsSlowV2(ArrayList<String> friendList1, ArrayList<String> friendList2)
    {
        ArrayList<String> mutuals = new ArrayList<>();
        
        for (String name1 : friendList1) 
        {
            for (String name2  : friendList2) 
            {
                if(name1.equalsIgnoreCase(name2))
                {
                    mutuals.add(name1);
                }
            }
        }
         
        return mutuals;
    }

    static ArrayList<String> getMutualFriendsFast(ArrayList<String> friendList1, ArrayList<String> friendList2)
    {
        ArrayList<String> mutuals = new ArrayList<>();
        HashSet<String> list1Set = new HashSet<>();
        for (String name1 : friendList1) 
        {
            list1Set.add(name1.toLowerCase());
        }
        
        for(String name2 : friendList2)
        {
            if(list1Set.contains(name2.toLowerCase()))
            {
                mutuals.add(name2);
            }
        }
        return mutuals;
    }

    static ArrayList<String> getMutualFriendsSuperFast(ArrayList<String> friendList1, ArrayList<String> friendList2)
    {
        ArrayList<String> mutuals = new ArrayList<>();
        HashMap<String, Integer> list1Map = new HashMap<String, Integer>();
        for (String name1 : friendList1) 
        {
            list1Map.put(name1.toLowerCase(), 1);
        }
        
        for(String name2 : friendList2)
        {
            if(list1Map.containsKey(name2.toLowerCase()))
            {
                mutuals.add(name2);
            }
        }
        return mutuals;
    }

    public static void main(String[] args) 
    {
        ArrayList<String> list1 = new ArrayList<String>();
        ArrayList<String> list2 = new ArrayList<String>();

        list1.add("Manas");
        list1.add("Kaushik");
        list1.add("Atharva");
        list1.add("Anmol");
        System.out.println(list1);

        list2.add("Ravi");
        list2.add("Kaushik");
        list2.add("Atharva");
        list2.add("Nishant");
        System.out.println(list2);

        ArrayList<String> mutuals = getMutualFriendsSlow(list1, list2);
        //System.out.println("Mutuals: " + mutuals);

        ArrayList<String> mutualsV2 = getMutualFriendsSlowV2(list1, list2);
        //System.out.println("Mutuals: " + mutualsV2);

        ArrayList<String> mutualsF = getMutualFriendsFast(list1, list2);
        //System.out.println("Mutuals: " + mutualsF);

        ArrayList<String> mutualsSF = getMutualFriendsSuperFast(list1, list2);
        System.out.println("Mutuals: " + mutualsSF);
    }
}
