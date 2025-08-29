package lab_12_Dec_interface;

public interface MobilePhoneInterface 
{
	  void insertSIM(SimCardInterface simCard);
	  void removeSIM();
	  void makeCall(String number);
	  void sendText(String number, String message);
       
}
