package Feb_07_Arraylist;

import java.util.ArrayList;
import java.util.ListIterator;

public class TraverseArrayList {
    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");

        // Traverse in forward direction
        System.out.println("Forward Traversal:");
        for (String fruit : list) {
            System.out.println(fruit);
        }

        // Traverse in backward direction using ListIterator
        System.out.println("\nBackward Traversal:");
        ListIterator<String> iterator = list.listIterator(list.size());
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}