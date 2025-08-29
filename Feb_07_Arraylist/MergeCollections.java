package Feb_07_Arraylist;


import java.util.ArrayList;
import java.util.Collection;

public class MergeCollections 
{
     public static void main(String args[])
     {
    	 Collection<String> f1 = new ArrayList<>();
    	 
    	 
    	 f1.add("Apple");
    	 f1.add("Banana");
    	 
    	 
    	 Collection<String> f2 = new ArrayList<>();
    	 f2.add("Cherry");
    	 f2.add("Date");
    	 
    	 Collection<String> mergelist = new ArrayList<>();
    	 
    	 mergelist.addAll(f1);
    	 mergelist.addAll(f2);
    	 
    	 System.out.println("Merged Fruits: " + mergelist);
    	 
    	 
     }
}
