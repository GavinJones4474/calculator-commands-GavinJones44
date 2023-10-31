package calc;

public class EnterCommand extends CalculatorCommand {
    private boolean previousNewNumber;
    public EnterCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousNewNumber = calculator.getNewNumber();

        calculator.enter();
    }

    public void unexecute() {
        calculator.setReadyForNewNumber(previousNewNumber);
    }
}
