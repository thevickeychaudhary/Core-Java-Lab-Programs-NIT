class Example20 {
		static int a;   // default value 0
		
		public static void main(String[] args) {
			System.out.println(Example20.a);    // 0
			Example20.a = Example20.initialize();
			System.out.println(Example20.a);   // 60 
		}

		static int initialize()
			{
			Example20.a = 50;
			return 60;
		}
		
	}