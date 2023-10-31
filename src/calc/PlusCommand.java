package calc;

import java.math.BigInteger;

public class PlusCommand extends CalculatorCommand {
    private BigInteger previousDisplay;
    private BigInteger previousAccumulator;

    public PlusCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousDisplay = new BigInteger(calculator.getDisplay());
        previousAccumulator = new BigInteger(calculator.getAccumulator());

        System.out.println("Add");
        calculator.plus();
    }

    public void unexecute() {
        calculator.setDisplay(previousDisplay.toString());
        calculator.setAccumulator(previousAccumulator.toString());
        System.out.println("Undo");
    }
}
