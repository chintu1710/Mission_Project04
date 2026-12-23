package in.co.rays.proj04test;

import java.util.HashMap;

import in.co.rays.proj04.util.EmailBuilder;
import in.co.rays.proj04.util.EmailMessage;
import in.co.rays.proj04.util.EmailUtility;

public class TestSMPT {
	public static void main(String[] args) {
		
		HashMap<String, String> map = new HashMap<String, String>();
		EmailMessage msg = new EmailMessage();
		
		map.put("login", "harshsinghal0506@gmail.com");
		map.put("password", "Harsh@123");
		
		msg.setTo(map.get("login"));
		msg.setSubject("Test Mail");
		
		
		msg.setMessage(EmailBuilder.getUserRegistrationMessage(map));
		
		msg.setMessageType(EmailMessage.HTML_MSG);
		
		
		EmailUtility.sendMail(msg);
		System.out.println("Test Mail Sent Successfully");

	}

}
