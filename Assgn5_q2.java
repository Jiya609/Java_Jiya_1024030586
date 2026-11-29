import java.util.Optional;

public class OptionalEmailDemo {
    public static void main(String[] args) {

        // Optional containing an email
        Optional<String> email =
                Optional.of("student@gmail.com");

        // Empty Optional
        Optional<String> emptyEmail =
                Optional.empty();

        // Display email using ifPresent()
        System.out.print("Email: ");
        email.ifPresent(System.out::println);

        // Default email using orElse()
        String defaultEmail =
                emptyEmail.orElse("No email provided");

        System.out.println("Default Email: " + defaultEmail);

        // Handle missing email using orElseThrow()
        try {
            String value = emptyEmail.orElseThrow(
                    () -> new RuntimeException("Email is missing!")
            );

            System.out.println(value);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
