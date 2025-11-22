import java.rmi.MarshalledObject;
import java.util.*;

public class CollectionFramework {
    public static void main(String[] args) {

        // ARRAY
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(1);
        arr.add(10);
        arr.add(40);
        arr.add(1);


        for (int i=0; i<arr.size(); i++) {
            System.out.println(arr.get(i));
        }

        // LINKED LIST

        List<Integer> llist = new LinkedList<>();
        llist.add(1);
        llist.add(10);

        Set<Integer> myset = new HashSet<>();
        myset.add(3);
        myset.add(9);

        Map <Integer, String> map = new HashMap<>();
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");

    }




}
