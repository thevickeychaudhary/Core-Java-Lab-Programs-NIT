package lab_24_Dec_LambdaExpression;

interface NITss
{
	int myInterface(int a);
	//void defalutFunction() 
	//{
		//System.out.println("Naresh I Technologies");
	//}
	
}
public class Java82 {
	public static void main(String[] args) {
		NITss nit = (int a) -> (a/5);
		int b = nit.myInterface(15);
		System.out.println(b);
	}
}
