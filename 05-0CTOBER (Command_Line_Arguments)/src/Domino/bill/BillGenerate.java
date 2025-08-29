package Domino.bill;

public class BillGenerate {

	public static void main(String[] args) {
		
		int roll = Integer.parseInt(args[0]);
		int puffs = Integer.parseInt(args[1]);
		int discount = Integer.parseInt(args[2]);
		
		int bill = (roll*4) +(puffs*3) - discount;
		
		System.out.println("Bill is : "+bill);
		
	}

}
