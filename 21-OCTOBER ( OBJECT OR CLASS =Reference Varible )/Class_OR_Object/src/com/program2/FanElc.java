package com.program2;

public class FanElc {

	public static void main(String[] args) {
		
		FanBlc bajaj = new FanBlc();
		
		bajaj.name = "Bajaj";
		bajaj.coil = "Copper";
		bajaj.wings = 3;
		
		// CALLING BEHAVIOUR
		
		bajaj.switchOff();
		bajaj.switchOn();
		
		System.out.println("---------------------------------");
		
        FanBlc usha = new FanBlc();
		
		usha.name = "Usha";
		usha.coil = "Alminium";
		usha.wings = 2;
		
		// CALLING BEHAVIOUR
		
		usha.switchOff();
		usha.switchOn();
		

	}

}
