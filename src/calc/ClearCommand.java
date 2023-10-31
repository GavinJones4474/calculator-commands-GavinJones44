package calc;

public class ClearCommand extends CalculatorCommand {
    private String previousDisplay;
    private String previousAccumulator;
    private String previousMemory;
    private boolean previousNewNumber;
    public ClearCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousDisplay = calculator.getDisplay();
        previousAccumulator = calculator.getAccumulator();
        previousMemory = calculator.getMemory();
        previousNewNumber = calculator.getNewNumber();

        calculator.clear();
    }

    public void unexecute() {
    }
}
