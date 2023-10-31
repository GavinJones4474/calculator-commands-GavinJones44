package calc;

import java.util.Scanner;
import java.util.Stack;

/**
 * Interface to calculator, taking commands (see the following code) and converting them
 * to calculator operations.
 *
 * @author R. Hasker
 */
public class Main {
    /**
     * Display user-visible status of calculator. Shows stored memory value if it
     * is not 0.
     *
     * @param c calculator to display
     */
    public static void show(Calculator c) {
        String display = "Display: " + c.result();
        if (!c.getMemory().equals("0"))
            display += " [Mem: " + c.getMemory() + "]";
        System.out.println(display);
    }

    /**
     * Main loop driving calculator: turns input into calculator commands
     * This procedure is long because it encapsulates a large case statement.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useDelimiter("\\s*"); // treat whitespace as a word separator
        Calculator calculator = new Calculator();
        Stack<CalculatorCommand> history = new Stack<>();
        Stack<CalculatorCommand> redoStack = new Stack<>();

        boolean doContinue = true;
        while (doContinue && in.hasNext()) {
            String text = in.next();
            for (char c : text.toCharArray()) {
                if (Character.isDigit(c))
                    calculator.appendDigit(c);
                else {
                    switch (Character.toLowerCase(c)) {
                        case 'q':
                            System.out.println("Quit");
                            doContinue = false;
                            break;
                        case '+':
                            execute(new PlusCommand(calculator), history, redoStack, calculator);
                            break;
                        case '-':
                            execute(new MinusCommand(calculator), history, redoStack, calculator);
                            break;
                        case '*':
                            execute(new TimesCommand(calculator), history, redoStack, calculator);
                            break;
                        case ',':
                            calculator.enter();
                            show(calculator);
                            break;
                        case 's':
                           execute(new SaveCommand(calculator), history, redoStack, calculator);
                            break;
                        case 'r':
                            execute(new RecallCommand(calculator), history, redoStack, calculator);
                            break;
                        case 'c':
                            execute(new ClearCommand(calculator), history, redoStack, calculator);
                            break;
                        case 'u':
                            undoLast(history, redoStack);
                            show(calculator);
                            break;
                        case 'd':
                            redoLast(history, redoStack);
                            show(calculator);
                            break;
                        default:
                            if (!Character.isISOControl(c))
                                System.out.println("Unrecognized command `" + c + "'");
                    }
                }
            }
        }
        // end of loop over input
        System.out.println("Final result: " + calculator.result());
    }

    private static void execute(CalculatorCommand command,
                                Stack<CalculatorCommand> history,
                                Stack<CalculatorCommand> redoStack,
                                Calculator calculator){
        command.execute();
        history.push(command);
        redoStack.clear();

        show(calculator);
    }

    private static void undoLast(Stack<CalculatorCommand> history,
                                 Stack<CalculatorCommand> redoStack) {
        if (!history.isEmpty()) {
            CalculatorCommand lastCommand = history.pop();
            lastCommand.unexecute();
            redoStack.push(lastCommand);
        } else {
            System.out.println("Undo");
            System.out.println("Nothing to undo");
        }
    }

    private static void redoLast(Stack<CalculatorCommand> history,
                                 Stack<CalculatorCommand> redoStack) {
        if (!redoStack.isEmpty()) {
            CalculatorCommand lastCommand = redoStack.pop();
            lastCommand.execute();
            history.push(lastCommand);
            System.out.println("Redo");
        } else {
            System.out.println("Redo");
            System.out.println("Nothing to redo");
        }
    }
}
