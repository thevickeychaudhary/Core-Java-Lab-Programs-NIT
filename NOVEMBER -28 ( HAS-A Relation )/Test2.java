class Demo {
	int x;
	int y;
	public Demo() {
		x = 10;
		y = x++; // y= 10 x=11
	}
	public Demo(int x, int y) 
	{
		this.x += this.x + x++; //  30
		this.y -= this.x + --y; // -79 = -30+49
	}
}
public class Test2 {
	public static void main(String[] args) {
		System.out.print(new Demo().x + new Demo().y); // 21
		Demo demo = new Demo(30, 50);
		System.out.println(" " + demo.x + " " + demo.y + " " + (new Demo().x - demo.y));
		                    // 30          // -79              90 = 11-(-79)
	}
}