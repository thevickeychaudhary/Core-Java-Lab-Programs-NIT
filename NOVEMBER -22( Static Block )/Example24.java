
	class Example24 {
		static 
		{
			Example24.a = m1();   // 50 
		}

		static int a = 50;

		public static void main(String[] args) 
		{
			System.out.println(a);  // second print 100 
		}

		static 
		{
			Example24.a = Example24.a+m1();  // 50+50 = 100
		}

		static int m1() 
		{
			Example24.a = 30;  
			return m2();   // have 50 from m2()
		}

		static int m2()
		{
			System.out.println(a);   // first print 30 
			return Example24.a+20;   // return 50
		}
	}