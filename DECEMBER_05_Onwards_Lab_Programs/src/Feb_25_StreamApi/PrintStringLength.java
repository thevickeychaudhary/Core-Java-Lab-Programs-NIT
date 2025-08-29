package Feb_25_StreamApi;

import java.util.Arrays;
import java.util.stream.Stream;

public class PrintStringLength {

	public static void main(String[] args) 
	{
	    String [] names = {"Raj","Rahul","Scott","Smith"};
	    
	    Stream<String> string = Stream.of(names);
	    
	   Object[] array = string.filter(str->str.toLowerCase().startsWith("s")).toArray();
	   
	   System.out.println(Arrays.toString(array));
	}

}

		/*
		 * Q2) WAP to print all the names from String array which contains 
    letter 'a' in the name.

    String[] names = {"Rahul", "Raj", "Arnav", "Scott", "Smith"};
    Output : Names Containing 'A' or 'a' : [Rahul, Raj, Arnav]
		 
		*/