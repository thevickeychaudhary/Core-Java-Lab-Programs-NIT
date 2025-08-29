package lab_24_Dec_LambdaExpression;
interface NIT
{
	public int myInterface(int a);
}
public class Java8 {
	public static void main(String[] args) {
		NIT nit = (a) -> a*5;
		int i = nit.myInterface(6);
		System.out.println(i);
	}
}