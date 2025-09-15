package es.grise.upm.profundizacion.subscriptionService;

public class EmailService {
	
	// Useful for testing
	boolean fakeResponse = false;
	
	// Useful for testing
	public EmailService(boolean fakeResponse) {
		
		this.fakeResponse = fakeResponse;
		
	}

	// Send a message
	public void sendMessage(String email, Message message) {
		
		// Implementation not required
		
	}
	
	// Undo sending a message
	public boolean cancelMessage(String email, Message message) {
		
		// Implementation not required
		return fakeResponse;
		
	}

}
