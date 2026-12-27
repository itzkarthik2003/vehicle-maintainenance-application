package com.examly.springapp.model;
public class EmailSender {

    private String recipient_email;
    private String subject;
    private String text;

   public String getRecipient_email() {
    return recipient_email;
   }
   public void setRecipient_email(String recipient_email) {
    this.recipient_email = recipient_email;
   }
   public EmailSender(String recipient_email, String subject, String text) {
    this.recipient_email = recipient_email;
    this.subject = subject;
    this.text = text;
}
   public String getSubject() {
    return subject;
   }
   public void setSubject(String subject) {
    this.subject = subject;
   }
   public String getText() {
    return text;
   }
   public void setText(String text) {
    this.text = text;
   }}
