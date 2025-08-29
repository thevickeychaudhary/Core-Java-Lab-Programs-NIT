package lab_12_Dec_interface;

class MobilePhone implements MobilePhoneInterface {
	  private SimCardInterface simCard;

	    @Override
	    public void insertSIM(SimCardInterface simCard) {
	        if (this.simCard != null) {
	            System.out.println("A SIM card is already inserted. Remove it first.");
	            return;
	        }
	        this.simCard = simCard;
	        simCard.activate();
	        System.out.println("Inserted " + simCard.networkProvider() + " SIM with number: " + simCard.gettingPhoneNumber());
	    }

	    @Override
	    public void removeSIM() {
	        if (this.simCard == null) {
	            System.out.println("No SIM card to remove.");
	            return;
	        }
	        simCard.deactive();
	        System.out.println("Removed " + simCard.networkProvider() + " SIM.");
	        this.simCard = null;
	    }

	    @Override
	    public void makeCall(String number) {
	        if (simCard == null) {
	            System.out.println("No SIM card inserted. Cannot make a call.");
	            return;
	        }
	        System.out.println("Making a call to " + number + " using " + simCard.networkProvider() + " SIM.");
	    }

	    @Override
	    public void sendText(String number, String message) {
	        if (simCard == null) {
	            System.out.println("No SIM card inserted. Cannot send a message.");
	            return;
	        }
	        System.out.println("Sending message: '" + message + "' to " + number + " using " + simCard.networkProvider() + " SIM.");
	    }
	}