class Example1 {
		static {
			Example1.a = m1(); // 50 
		}

		static int a = 50;

		public static void main(String[] args) {
			System.out.println(a);  // 50
		}

		static {
			Example1.a = Example1.a+m1();
		}

		static int m1() {
			Example1.a = 30;
			return m2();  // 50 
		}

		static int m2() {
			System.out.println(a);  // 30
			return Example1.a+20;  // 50 
		}
	}
	