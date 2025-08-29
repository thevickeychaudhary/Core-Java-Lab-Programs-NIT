package lab_12_Dec_interface;

public class MobileSimCardDemo {

	public static void main(String[] args)
	{
		 // Create instances of SIM cards
        SimCardInterface jio = new Jio("9876543210");
        SimCardInterface airtel = new Airtel("8765432109");
        SimCardInterface bsnl = new Bsnl("7654321098");

        // Create a MobilePhone instance
        MobilePhone phone = new MobilePhone();

        // Insert Jio SIM and perform actions
        phone.insertSIM(jio);
        phone.makeCall("1234567890");
        phone.sendText("1234567890", "Hello, this is a test message.");
        phone.removeSIM();

        // Insert Airtel SIM and perform actions
        phone.insertSIM(airtel);
        phone.makeCall("0987654321");
        phone.sendText("0987654321", "Another test message.");
        phone.removeSIM();

        // Insert BSNL SIM and perform actions
        phone.insertSIM(bsnl);
        phone.makeCall("1122334455");
        phone.sendText("1122334455", "Final test message.");
        phone.removeSIM();
		
	}

}
