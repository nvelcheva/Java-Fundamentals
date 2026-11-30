
interface Message {
    void send(String recipient, String content);
}


class EmailMessage implements Message {
    @Override
    public void send(String recipient, String content) {
        System.out.println("Sending EMAIL to " + recipient + ": " + content);
    }
}


class SMSMessage implements Message {
    @Override
    public void send(String recipient, String content) {
        System.out.println("Sending SMS to " + recipient + ": " + content);
    }
}


class PushNotification implements Message {
    @Override
    public void send(String recipient, String content) {
        System.out.println("Sending PUSH to " + recipient + ": " + content);
    }
}


class MessageFactory {
    public static Message createMessage(String type) {
        if (type == null) {
            return null;
        }
        switch (type.toUpperCase()) {
            case "EMAIL":
                return new EmailMessage();
            case "SMS":
                return new SMSMessage();
            case "PUSH":
                return new PushNotification();
            default:
                throw new IllegalArgumentException("Unknown message type: " + type);
        }
    }
}


public class FactoryPattern {
    public static void main(String[] args) {
        Message email = MessageFactory.createMessage("EMAIL");
        email.send("student@example.com", "Exam tomorrow!");

        Message sms = MessageFactory.createMessage("SMS");
        sms.send("+359888123456", "Your code is ready.");

        Message push = MessageFactory.createMessage("PUSH");
        push.send("Student123", "New assignment available.");
    }
} 
    

