	class Example19 {
	 static
		{
			 int x = 10;
			Example19.x = x+x;
			System.out.println("first execution :");
			
		} 

		static int x;
		{
		System.out.println(" Non Stati-Block");
		}
		
		public static void main(String[] args) 
		{
			new Example19();
			System.out.println("Class Level X : "+Example19.x);
		}

		static 
		{
			x = x+Example19.x;
			System.out.println(" Second execution :");
		}
	}
