package InterFace_Test;

interface NumberChecker
{
    boolean checkNumber(int number);
}

interface CharChecker
{
    void checkChar(char ch);
}

public class FunctionDemo 
{

   
    public static boolean isPrime(int num) 
    {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) 
        {
            if (num % i == 0) 
            	return false;
        }
        return true;
    }

    public static void main(String[] args) 
    {
      
        NumberChecker numberChecker = new NumberChecker()
        {
            @Override
            public boolean checkNumber(int number) 
            {
                return isPrime(number);
            }
        };

        int testNumber = 8;
        System.out.println("Is " + testNumber + " a prime number? " + numberChecker.checkNumber(testNumber));
        
        CharChecker charChecker = new CharChecker() 
        {
            @Override
            public void checkChar(char ch) 
            {
                int asciiValue = (int) ch;
                boolean result = isPrime(asciiValue);
                System.out.println("Is ASCII value of '" + ch + "' (" + asciiValue + ")\n a prime number? " + result);
            }
        };

        char testChar = 'c';
        charChecker.checkChar(testChar);
    }
}
