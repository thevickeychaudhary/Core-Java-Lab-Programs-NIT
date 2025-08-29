package lab_24_Dec_LambdaExpression;

interface NITs
{
	void myInterface(int a);
	
}
public class Java81 {
	public static void main(String[] args) {
		NITs nit = (int a) -> 
		{
			System.out.println(a+5);
		};
		
		nit.myInterface(15);
	}
}