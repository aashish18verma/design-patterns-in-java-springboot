package creational.factory;


public class Factory {
    public static Notification createNotification(String type){
        if(type == null || type.isEmpty()){
            return  null;
        }
        return switch (type.toUpperCase()){
            case "SMS" -> new SMSNotification();
            case "EMAIL" -> new EmailNotification();
            default -> throw new IllegalStateException("Unexpected value: " + type.toUpperCase());
        };
    }
}
