package behavioural.chainOfResponsibility;

public class LengthValidator extends Validator {
    private int minLength;

    public LengthValidator(int minLength) {
        this.minLength = minLength;
    }

    @Override
    protected void check(String input) {
        if (input.length() < minLength) {
            throw new IllegalArgumentException("Input must be at least " + minLength + " characters long");
        }
    }
}
