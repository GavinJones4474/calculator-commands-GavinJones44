package calc;

public class AppendDigitCommand extends CalculatorCommand {
    private String previousDisplay;
    private boolean previousNewNumber;
    private char digit;
    public AppendDigitCommand(Calculator c, char digit) {
        super(c);
        this.digit = digit;
    }

    public void execute() {
        previousDisplay = calculator.getDisplay();
        previousNewNumber = calculator.getNewNumber();

        calculator.appendDigit(digit);
    }

    public void unexecute() {
        calculator.setDisplay(previousDisplay);
        calculator.setReadyForNewNumber(previousNewNumber);
    }
}
