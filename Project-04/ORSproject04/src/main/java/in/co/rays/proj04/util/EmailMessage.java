package in.co.rays.proj04.util;

/** Data transfer object used to build and send email messages. */
public class EmailMessage {

	public static final int HTML_MSG = 1;
	public static final int TEXT_MSG = 2;
	public static final String REGISTRATION_PHOTO_CID = "ors-registration-photo";

	private String to;
	private String from;
	private String cc;
	private String bcc;
	private String subject;
	private String message;
	private int messageType = TEXT_MSG;

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
	}

	public String getCc() {
		return cc;
	}

	public void setCc(String cc) {
		this.cc = cc;
	}

	public String getBcc() {
		return bcc;
	}

	public void setBcc(String bcc) {
		this.bcc = bcc;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getMessageType() {
		return messageType;
	}

	public void setMessageType(int messageType) {
		if (messageType != HTML_MSG && messageType != TEXT_MSG) {
			throw new IllegalArgumentException("messageType must be HTML_MSG or TEXT_MSG");
		}
		this.messageType = messageType;
	}

	public boolean isHtmlMessage() {
		return messageType == HTML_MSG;
	}
}
