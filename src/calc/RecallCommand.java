package calc;

import java.math.BigInteger;

public class RecallCommand extends CalculatorCommand {
    private BigInteger previousDisplay;
    public RecallCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousDisplay = new BigInteger(calculator.getDisplay());

        calculator.recallFromMemory();
    }

    public void unexecute() {
        calculator.setDisplay(previousDisplay.toString());
    }
}
