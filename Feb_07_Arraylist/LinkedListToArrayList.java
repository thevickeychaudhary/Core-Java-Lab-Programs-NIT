package Feb_07_Arraylist;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListToArrayList {
    public static void main(String[] args) {
        // Create a LinkedList
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Apple");
        linkedList.add("Banana");
        linkedList.add("Cherry");

        // Convert LinkedList to ArrayList
        ArrayList<String> arrayList = new ArrayList<>(linkedList);

        // Print ArrayList
        System.out.println("ArrayList: " + arrayList);
    }
}