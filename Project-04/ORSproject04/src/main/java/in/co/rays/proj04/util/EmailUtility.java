package in.co.rays.proj04.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.ResourceBundle;

import in.co.rays.proj04.expetion.ApplicationException;
import jakarta.activation.DataHandler;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.util.ByteArrayDataSource;

public class EmailUtility {
	private static final ResourceBundle rb = ResourceBundle.getBundle("in.co.rays.proj04.bundle.System");
	private static final String SMTP_HOST_NAME = rb.getString("smtp.server");
	private static final String SMTP_PORT = rb.getString("smtp.port");
	private static final String emailFromAddress = rb.getString("email.login");
	private static final String emailPassword = rb.getString("email.pwd");
	private static final String PHOTO_CID = EmailMessage.REGISTRATION_PHOTO_CID;
	private static final String PHOTO_RESOURCE = "/images/ors-registration-photo.jpeg";
	private static final String LOCAL_PHOTO_PATH = "C:\\Users\\rohit\\OneDrive\\Pictures\\WhatsApp Image 2026-12-09 at 12.41.52 PM.jpeg";

	private static Session createSession() {
		Properties props = new Properties();
		props.put("mail.smtp.host", SMTP_HOST_NAME);
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.port", SMTP_PORT);
		boolean implicitTls = "465".equals(SMTP_PORT);
		props.put("mail.smtp.ssl.enable", Boolean.toString(implicitTls));
		props.put("mail.smtp.starttls.enable", Boolean.toString(!implicitTls));
		return Session.getInstance(props, new jakarta.mail.Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(emailFromAddress, emailPassword);
			}
		});
	}

	private static InputStream openRegistrationPhoto() throws IOException {
		InputStream resource = EmailUtility.class.getResourceAsStream(PHOTO_RESOURCE);
		if (resource != null)
			return resource;

		String configuredPath = System.getProperty("ors.registration.photo");
		if (configuredPath == null || configuredPath.isBlank())
			configuredPath = LOCAL_PHOTO_PATH;
		Path path = Path.of(configuredPath);
		return Files.isRegularFile(path) ? Files.newInputStream(path) : null;
	}

	private static MimeMultipart createInlinePhotoMessage(String html) throws Exception {
		MimeMultipart related = new MimeMultipart("related");
		MimeBodyPart htmlPart = new MimeBodyPart();
		htmlPart.setContent(html, "text/html; charset=UTF-8");
		related.addBodyPart(htmlPart);

		try (InputStream input = openRegistrationPhoto()) {
			if (input == null) {
				throw new ApplicationException(
						"Email image not found. Copy it to src/main/resources/images/ors-registration-photo.jpeg or set -Dors.registration.photo to the image file path.");
			}
			ByteArrayOutputStream bytes = new ByteArrayOutputStream();
			input.transferTo(bytes);

			MimeBodyPart imagePart = new MimeBodyPart();
			imagePart.setDataHandler(new DataHandler(new ByteArrayDataSource(bytes.toByteArray(), "image/jpeg")));
			imagePart.setHeader("Content-ID", "<" + PHOTO_CID + ">");
			imagePart.setDisposition(MimeBodyPart.INLINE);
			imagePart.setFileName("ors-registration-photo.jpeg");
			related.addBodyPart(imagePart);
		}
		return related;
	}

	public static void sendMail(EmailMessage emailMessageDTO) throws ApplicationException {
		if (emailMessageDTO == null) {
			throw new IllegalArgumentException("emailMessageDTO must not be null");
		}

		try {
			Session session = createSession();
			MimeMessage msg = new MimeMessage(session);
			msg.setFrom(new InternetAddress(emailFromAddress));
			setRecipients(msg, Message.RecipientType.TO, emailMessageDTO.getTo());
			setRecipients(msg, Message.RecipientType.CC, emailMessageDTO.getCc());
			setRecipients(msg, Message.RecipientType.BCC, emailMessageDTO.getBcc());
			msg.setSubject(emailMessageDTO.getSubject(), "UTF-8");

			String message = emailMessageDTO.getMessage() == null ? "" : emailMessageDTO.getMessage();
			if (emailMessageDTO.getMessageType() == EmailMessage.HTML_MSG) {
				if (message.contains("cid:" + PHOTO_CID)) {
					msg.setContent(createInlinePhotoMessage(message));
				} else {
					msg.setContent(message, "text/html; charset=UTF-8");
				}
			} else {
				msg.setContent(message, "text/plain; charset=UTF-8");
			}
			Transport.send(msg);
		} catch (Exception ex) {
			throw new ApplicationException("Email send failed: " + ex.getMessage());
		}
	}

	private static void setRecipients(Message msg, Message.RecipientType type, String recipients) throws Exception {
		if (recipients == null || recipients.isBlank())
			return;
		String[] parts = recipients.split(",");
		InternetAddress[] addresses = new InternetAddress[parts.length];
		for (int i = 0; i < parts.length; i++) {
			addresses[i] = new InternetAddress(parts[i].trim());
		}
		msg.setRecipients(type, addresses);
	}
}
