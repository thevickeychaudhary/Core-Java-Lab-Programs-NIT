package Feb_25_StreamApi;

import java.util.Arrays;
import java.util.stream.Stream;

public class PrimeNumbers
{
    public static void main(String args[])
    {
    	Integer []numbers = {2,3,4,5,6,7,8,9};
    	
    	Stream<Integer> stream =Stream.of(numbers);
    	
    	Object[] prime = Arrays.stream(numbers).filter(PrimeNumbers::isPrime).toArray();
    	
    	System.out.println(Arrays.toString(prime));
    }
    
    public static boolean isPrime(Integer num)
    {
    	if(num<2)
    	{
    		return false;
    	}
    	for(int i=2;i<=Math.sqrt(num);i++)
    	{
    		if(num%i==0)
    		{
    			return false;
    		}
    		
    	}
		return true;
    }
}
