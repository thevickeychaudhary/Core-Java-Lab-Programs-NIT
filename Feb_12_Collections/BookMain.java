package Feb_12_Collections;


import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

public class BookMain 
{
    public static void main(String args[])
    {
    	TreeSet<Book> book = new TreeSet<>();
    	
    	book.add(new Book("Jamin pr","Unknown"));
    	book.add(new Book("ZZZZ","Grant Cardone"));
    	book.add(new Book("Think And Grow Rich","Hill"));
    	book.add(new Book("Atomic Habits","Z"));
    	
    	
    	System.out.println("Original Data");
    	
    	book.forEach(System.out::println);
    	
    	
    	System.out.println("Sorted data based on alphabetic order :");
    	  Iterator<Book> descItr = book.descendingIterator();
    	     descItr.forEachRemaining(System.out::println); 

    	
    
    	
    	
    }
}
