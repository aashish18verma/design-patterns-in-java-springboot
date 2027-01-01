package behavioural.chainOfResponsibility;

public abstract class Validator {

    protected Validator nextValidator;

    // This method sets the next validator in the chain and returns it for chaining.
    public Validator setNextValidator(Validator nextValidator) {
        this.nextValidator = nextValidator;
        return nextValidator;
    }

    public  void validate(String input){
        if (nextValidator != null) {
            nextValidator.validate(input);
        }
    }

    protected abstract void check(String input);
}
