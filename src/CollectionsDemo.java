import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        // ArrayList (like a Python list)
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        Collections.sort(list);
        System.out.println(list);

        // HashMap (like a Python dict)
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 3);
        map.put("banana", 5);
        System.out.println(map.getOrDefault("cherry", 0));
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
