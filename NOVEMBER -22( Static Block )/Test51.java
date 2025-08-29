class Test51 { 
	 int x = 10;  
	public static void main(String[] args) 
	{ 
		System.out.println(x); 
	} 
	static
	{ 
		System.out.print(x + " "); 
	} 
}


// Ans :  Error -> non-static variable x cannot be referenced from a static context
                  