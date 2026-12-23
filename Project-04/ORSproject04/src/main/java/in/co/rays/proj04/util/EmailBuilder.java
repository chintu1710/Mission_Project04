package in.co.rays.proj04.util;

import java.util.HashMap;

public class EmailBuilder {

    private static String value(HashMap<String, String> map, String key) {
        String value = map == null ? null : map.get(key);
        return value == null ? "" : value;
    }

    private static String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    public static String getUserRegistrationMessage(HashMap<String, String> map) {
        String firstName = value(map, "firstName");
        String greetingName = firstName.isBlank() ? "there" : escapeHtml(firstName);
        String login = escapeHtml(value(map, "login"));
        String password = escapeHtml(value(map, "password"));

        StringBuilder msg = new StringBuilder(2400);
        msg.append("<!doctype html><html><head><meta charset=\"UTF-8\"></head>");
        msg.append("<body style=\"margin:0;padding:0;background:#f2f2f2;font-family:Arial,Helvetica,sans-serif;color:#333333;\">");
        msg.append("<table role=\"presentation\" width=\"100%\" cellspacing=\"0\" cellpadding=\"0\" border=\"0\" style=\"background:#f2f2f2;padding:24px 8px;\"><tr><td align=\"center\">");
        msg.append("<table role=\"presentation\" width=\"600\" cellspacing=\"0\" cellpadding=\"0\" border=\"0\" style=\"width:100%;max-width:600px;background:#ffffff;border-collapse:collapse;\">");

        msg.append("<tr><td style=\"background:#b8d943;padding:16px 22px;color:#322044;font-size:20px;font-weight:bold;\">RAYS TECHNOLOGIES");
        msg.append("<span style=\"float:right;background:#b640d0;color:#ffffff;padding:7px 12px;font-size:13px;\">ORS STUDENT PORTAL</span></td></tr>");

        msg.append("<tr><td style=\"background:#47245d;padding:0;\"><table role=\"presentation\" width=\"100%\" cellspacing=\"0\" cellpadding=\"0\" border=\"0\"><tr>");
        msg.append("<td width=\"54%\" valign=\"middle\" style=\"padding:26px 20px;color:#ffffff;\">");
        msg.append("<div style=\"font-size:13px;letter-spacing:1px;color:#b8d943;font-weight:bold;\">REGISTRATION COMPLETE</div>");
        msg.append("<h1 style=\"margin:10px 0 8px;font-size:28px;line-height:1.15;color:#ffffff;\">Welcome to ORS, ").append(greetingName).append("!</h1>");
        msg.append("<p style=\"margin:0;font-size:15px;line-height:1.55;color:#f4edf7;\">Your account is ready. Sign in to access your student portal and marksheet details.</p>");
        msg.append("</td><td width=\"46%\" align=\"right\" valign=\"middle\" style=\"padding:0;\">");
        msg.append("<img src=\"cid:ors-registration-photo\" alt=\"Welcome to Rays Technologies\" width=\"270\" style=\"display:block;width:100%;max-width:270px;height:auto;border:0;\">");
        msg.append("</td></tr></table></td></tr>");

        msg.append("<tr><td style=\"padding:24px 28px 8px;font-size:15px;line-height:1.6;\">");
        msg.append("<p style=\"margin:0 0 14px;\">Congratulations on registering with ORS. You can access your account online and check your marksheet details anytime.</p>");
        msg.append("<p style=\"margin:0 0 18px;\">Log in at <a href=\"http://ors.sunraystechnologies.com\" style=\"color:#8c2ca8;font-weight:bold;\">ors.sunraystechnologies.com</a> using these credentials:</p>");
        msg.append("</td></tr>");

        msg.append("<tr><td style=\"padding:0 28px 22px;\"><table role=\"presentation\" width=\"100%\" cellspacing=\"0\" cellpadding=\"0\" border=\"0\" style=\"background:#f7f4f8;border-left:5px solid #b640d0;\">");
        msg.append("<tr><td style=\"padding:15px 18px;font-size:15px;line-height:1.8;\"><strong>Login ID:</strong> ").append(login).append("<br><strong>Password:</strong> ").append(password).append("</td></tr></table></td></tr>");

        msg.append("<tr><td align=\"center\" style=\"padding:0 28px 26px;\"><table role=\"presentation\" cellspacing=\"0\" cellpadding=\"0\" border=\"0\"><tr><td bgcolor=\"#b8d943\" style=\"padding:12px 28px;\"><a href=\"http://ors.sunraystechnologies.com\" style=\"font-size:15px;font-weight:bold;color:#322044;text-decoration:none;\">LOGIN TO ORS</a></td></tr></table></td></tr>");

        msg.append("<tr><td style=\"background:#b640d0;padding:18px 24px;text-align:center;color:#ffffff;font-size:14px;line-height:1.55;\"><strong style=\"color:#e5ff72;\">SECURITY TIP</strong><br>For your security, change your password after your first login.</td></tr>");
        msg.append("<tr><td style=\"padding:20px 24px;text-align:center;font-size:13px;line-height:1.65;color:#555555;\">");
        msg.append("Need help? Call +91 98273 60504 or 0731-4249244, or email <a href=\"mailto:hrd@sunrays.co.in\" style=\"color:#8c2ca8;\">hrd@sunrays.co.in</a>.<br>");
        msg.append("We look forward to supporting you.<br><a href=\"http://www.sunrays.co.in\" style=\"color:#8c2ca8;font-weight:bold;\">Rays Technologies</a></td></tr>");
        msg.append("</table></td></tr></table></body></html>");
        return msg.toString();
    }

    public static String getForgetPasswordMessage(HashMap<String, String> map) {
        StringBuilder msg = new StringBuilder();
        msg.append("<html><body><h1>Your password has been recovered, ")
           .append(escapeHtml(value(map, "firstName"))).append(" ")
           .append(escapeHtml(value(map, "lastName"))).append("</h1><p><strong>Login ID: ")
           .append(escapeHtml(value(map, "login"))).append("<br>Password: ")
           .append(escapeHtml(value(map, "password"))).append("</strong></p></body></html>");
        return msg.toString();
    }

    public static String getChangePasswordMessage(HashMap<String, String> map) {
        StringBuilder msg = new StringBuilder();
        msg.append("<html><body><h1>Your password has been changed successfully, ")
           .append(escapeHtml(value(map, "firstName"))).append(" ")
           .append(escapeHtml(value(map, "lastName"))).append("</h1><p><strong>Login ID: ")
           .append(escapeHtml(value(map, "login"))).append("<br>Password: ")
           .append(escapeHtml(value(map, "password"))).append("</strong></p></body></html>");
        return msg.toString();
    }
}
