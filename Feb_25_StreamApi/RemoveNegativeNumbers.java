package Feb_25_StreamApi;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 Q1) WAP to remove Negative Numbers from an Integer Array.

    Integer[] numbers = {-10, -5, 0, 5, 10, 15, -20};
   
    Output : Positive Numbers: [5, 10, 15]
 */
public class RemoveNegativeNumbers
{
     public static void main(String args[])
     {
    	 Integer []numbers = {-10,-5,0,5,10,15,-20};
    	 
    	 Stream<Integer> stream = Arrays.stream(numbers);
    	 Object[] stream1 = stream.filter(ele -> ele>0).toArray();
         System.out.println(Arrays.toString(stream1));
    	 
     }
}