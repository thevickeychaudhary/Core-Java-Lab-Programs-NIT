class Test52 { 
	int x = 10; 
	public static void main(String[] args) 
	{ 
		Test52 t1 = new Test52(); 
		System.out.println(t1.x);   // second exection
	} 
	static
	{ 
		int x = 20; 
		System.out.print(x + " ");   // first executin
	} 
}