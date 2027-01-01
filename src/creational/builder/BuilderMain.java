package creational.builder;

public class BuilderMain {
        public static void main(String[] args) {
                User user = new User.Builder()
                        .name("John Doe")
                        .email("test@gmial.com")
                        .phone("1234567890")
                        .build();
                System.out.println("User created: " + user);
        }
}
