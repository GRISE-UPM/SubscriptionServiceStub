package es.grise.upm.profundizacion.subscriptionService;

import java.util.Collection;

public class SubscriptionService {

	private Collection <User> subscribers;
	private EmailService emailService;
	
	public SubscriptionService(EmailService emailService) {
		this.emailService = emailService;
	}

	public void addSubscriber(User user) {}
	
	public void removeSubscriber(User user) {}
	
	public int sendMessage(Message message) {
		
		return 0;
		
	}
	
	public int cancelMessage(Message message) {
		
		return 0;
		
	}

}
