package calc;

import java.math.BigInteger;

public class SaveCommand extends CalculatorCommand {
    private BigInteger previousMemory;
    private BigInteger previousDisplay;
    public SaveCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousMemory = new BigInteger(calculator.getMemory());
        previousDisplay = new BigInteger(calculator.getDisplay());

        calculator.saveToMemory();
    }

    public void unexecute() {
        calculator.setMemory(previousMemory.toString());
        calculator.setDisplay(previousDisplay.toString());
    }
}
