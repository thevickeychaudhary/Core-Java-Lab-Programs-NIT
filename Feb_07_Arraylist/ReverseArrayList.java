package Feb_07_Arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseArrayList {
    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");

        // Print original list
        System.out.println("Original List: " + list);

        // Reverse the list using Collections.reverse()
        Collections.reverse(list);

        // Print reversed list
        System.out.println("Reversed List: " + list);
    }
}