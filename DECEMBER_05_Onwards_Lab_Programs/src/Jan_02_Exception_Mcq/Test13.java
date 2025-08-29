package Jan_02_Exception_Mcq;

import java.io.IOException;

public class 	Test13 {
	void nit() throws IOException  
	{
		throw new java.io.IOException();
	}
	public static void main(String[] args) {
		Test13 ab = new Test13();
		try {
			ab.nit();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		System.out.println("Executed");
	}
}
