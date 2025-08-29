package Feb_04_All_9_way_Object;

import java.util.*;
import java.util.stream.*;

public class CollectionTraversalDemo {
    public static void main(String[] args) {
        // Sample Collection (List)
        List<String> list = Arrays.asList("A", "B", "C", "D", "E");

        // 1. Using for-each loop
        System.out.println("1. Using for-each loop:");
        for (String item : list) {
            System.out.println(item);
        }

        // 2. Using Iterator
        System.out.println("\n2. Using Iterator:");
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 3. Using ListIterator (Forward & Backward)
        System.out.println("\n3. Using ListIterator (Forward):");
        ListIterator<String> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }
        System.out.println("\n3. Using ListIterator (Backward):");
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // 4. Using for loop with index (For List only)
        System.out.println("\n4. Using for loop with index:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        // 5. Using Enumeration (Works with Vector)
        System.out.println("\n5. Using Enumeration:");
        Vector<String> vector = new Vector<>(list);
        Enumeration<String> enumeration = vector.elements();
        while (enumeration.hasMoreElements()) {
            System.out.println(enumeration.nextElement());
        }

        // 6. Using Stream API
        System.out.println("\n6. Using Stream API:");
        list.stream().forEach(System.out::println);

        // 7. Using Parallel Stream
        System.out.println("\n7. Using Parallel Stream:");
        list.parallelStream().forEach(System.out::println);

        // 8. Using forEach() method
        System.out.println("\n8. Using forEach() method:");
        list.forEach(System.out::println);

        // 9. Using Apache Commons CollectionUtils.forAllDo() (Requires External Library)
        // Uncomment the below lines if you have Apache Commons Collections dependency
        /*
        System.out.println("\n9. Using Apache Commons CollectionUtils:");
        CollectionUtils.forAllDo(list, (Closure<String>) item -> System.out.println(item));
        */
    }
}

