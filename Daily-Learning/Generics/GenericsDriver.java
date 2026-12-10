public class GenericsDriver 
{
    public static void main(String[] args) 
    {
        Box<Integer> box = new Box<Integer>(10);
        int value = box.get();
        System.out.println(value); 
        System.out.println("Is Empty? " + box.isEmpty());
        
        Box<String> Sbox = new Box<String>("Manas");
        System.out.println(Sbox.get());

        Pair< String, Integer> pair = new Pair<String, Integer>("Manas", 5);
        System.out.println(pair.getKey());
        System.out.println(pair.getValue());
    }
}
