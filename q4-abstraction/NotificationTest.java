
/*
 * Name: Mavis Akua Danquah
 * Student ID: 22475283
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        String longMessage = "A".repeat(170);

        Notification sms = new SmsNotification(
                "0241234567",
                longMessage
        );

        Notification invalidSms = new SmsNotification(
                "12345",
                "Your registration was unsuccessful."
        );

        Notification email = new EmailNotification(
                "student@example.com",
                "Your examination timetable is ready."
        );

        Notification push = new PushNotification(
                "tok_1234567890",
                "You have a new notification."
        );

        service.add(sms);
        service.add(invalidSms);
        service.add(email);
        service.add(push);

        System.out.println("STUDENT NOTIFICATION SERVICE");
        System.out.println("----------------------------");

        double totalCost = service.sendAll();

        System.out.println();
        System.out.printf("Total Notification Cost: GHS %.2f%n", totalCost);

        System.out.println();
        System.out.println("SCHEDULED NOTIFICATIONS");
        System.out.println("-----------------------");

        service.scheduleAll("2026-12-30 09:00");
    }
}
