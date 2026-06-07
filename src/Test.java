public class Test {
    static void main() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        System.out.println("PUT");
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        map.put("A", 10);


        System.out.println("GET");
        System.out.println("get('A'): " + map.get("A"));
        System.out.println("get('B'): " + map.get("B"));
        System.out.println("get('C'): " + map.get("C"));
        System.out.println("get('X'): " + map.get("X"));

        System.out.println("REMOVE");
        System.out.println("remove('B'): " + map.remove("B"));
        System.out.println("remove('B') again: " + map.remove("B"));

        System.out.println("ПОСЛЕ УДАЛЕНИЯ");
        System.out.println("get('B'): " + map.get("B"));
        System.out.println("get('A'): " + map.get("A"));

        System.out.println("NULL KEY");
        map.put(null, 999);
        System.out.println("get(null): " + map.get(null));
    }
}


