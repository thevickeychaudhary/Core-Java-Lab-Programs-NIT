package lab_24_Dec_LambdaExpression;

interface NITi
{
	
	void myInterface(int a);
	
	default void defalutFunction() 
	{
		System.out.println("Naresh I Technologies");
	}
	static void d() 
	{
		System.out.println("Static method");
	}
	
	
}
public class Java83 {
	public static void main(String[] args) {
		NITi nit = (int a) -> System.out.println(a/5);
		nit.myInterface(15);
		nit.defalutFunction();
		NITi.d();
	}
}