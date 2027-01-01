package behavioural.chainOfResponsibility;

public class Main {
    public static void main(String[] args) {
        // Create validators
        Validator nonEmptyValidator = new NonEmptyValidator();
        Validator lengthValidator = new LengthValidator(5);

        // Set up the chain of responsibility
        nonEmptyValidator.setNextValidator(lengthValidator);

        // Test the validation chain
        String input = "Hello";
        try {
            nonEmptyValidator.validate(input);
            System.out.println("Validation passed for input: " + input);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }

        input = "";
        try {
            nonEmptyValidator.validate(input);
            System.out.println("Validation passed for input: " + input);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }

        input = "Hi";
        try {
            nonEmptyValidator.validate(input);
            System.out.println("Validation passed for input: " + input);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
    }
}
