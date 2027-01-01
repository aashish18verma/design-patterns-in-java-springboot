package behavioural.chainOfResponsibility;

public class NonEmptyValidator extends Validator{
    @Override
    protected void check(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty");
        }
    }
}
