class Demo {
	int x;
	int y;
	public Demo() 
		{
		x = 10;
		y = x++;  // y=10 , x= 11 
		//System.out.println("y = "+y);
		
		x = this.y + this.x;  // 21 (x = this.y =11 + this.x =10)
		//System.out.println("x = "+x);
		
		this.y = x + this.y;  // 31   (   this.y = x=21 + this.y=10)
		//System.out.println("y = "+y);
	}
	public Demo(int x, int y) {
		this.x = this.x + x;  //20  // x=0
		this.y = this.x + y;  //65 = 20+45  // y=45
	}
}
public class Test1 {
	public static void main(String[] args) {
		System.out.print(new Demo().x + new Demo().y); // 52
		Demo demo = new Demo(20, 45);
		System.out.println(" " + demo.x + " " + demo.y + " " + (new Demo().x - demo.y));  
		                     //  x= 20       y= 65              -44=(21-65)
	}
}
