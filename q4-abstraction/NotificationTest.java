// Albert Nagotey | 224900079 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lab is at 2pm."));
        // "x".repeat(170) makes a message of 170 characters, so it costs two units
        service.add(new SmsNotification("0209876543", "x".repeat(170)));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new EmailNotification("ama.mensah@ug", "No dot after the @."));
        service.add(new PushNotification("tok_abc12345", "New notice from the faculty."));
        service.add(new PushNotification("tok_1", "Token too short."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
