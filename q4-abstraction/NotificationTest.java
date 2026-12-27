// Patrick Tetteh - 22437892 - Q4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0244123456",
                "Your DCIT 201 lab is tomorrow at 10am in Lab 3."));
        service.add(new EmailNotification("patrick@st.ug.edu.gh",
                "Assignment 1 deadline reminder for all students."));
        service.add(new PushNotification("tok_abc123456789",
                "New announcement posted on Sakai."));
        service.add(new SmsNotification("12345",
                "This one should fail because the number is invalid."));
        service.add(new SmsNotification("0551234567",
                "This is a very long SMS message from the Department of Computer Science to remind all DCIT 201 students that the lab session, the assignment submission, and the demo preparation are all happening this week, so please come prepared."));

        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);

        System.out.println("\nScheduling:");
        service.scheduleAll("2026-12-28 09:00");
    }
}