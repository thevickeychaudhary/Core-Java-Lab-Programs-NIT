package lab_24_Dec_LambdaExpression;

interface NIT1
{
	String myInterface();
}
public class Java84 {
	public static void main(String[] args) {
		NIT1 nit = () -> {
                             return "NareshITechnologies";
                          };
        
        System.out.println(nit.myInterface());
	}
}