package Feb_07_Arraylist;

import java.util.ArrayList;
import java.util.Collection;

public class RemoveFromArrayList {
    public static void main(String[] args) {
        // Create an ArrayList of integers
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Original List: " + numbers);

        // Remove element using List.remove(int index)
        numbers.remove(2); // Removes the element at index 2 (30)
        System.out.println("After List.remove(2): " + numbers);

        // Remove element using Collection.remove(Object o)
        numbers.remove(Integer.valueOf(20)); // Removes the element with value 20
        System.out.println("After Collection.remove(20): " + numbers);
    }
}