import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

/**
 * Stack-Based Calculator using Java Swing
 * Demonstrates stack operations with a GUI interface.
 */
public class SimpleCalculator {

    private Stack<Double> stack = new Stack<>();
    private JTextField inputField;
    private JTextArea stackArea;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimpleCalculator calculator = new SimpleCalculator();
            calculator.createAndShowGUI();
        });
    }

    /* =========================
       GUI SETUP
     ========================= */
    private void createAndShowGUI() {
        JFrame frame = new JFrame("Stack-Based Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        inputField = new JTextField();
        inputField.setEditable(false);
        inputField.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(inputField, BorderLayout.NORTH);

        stackArea = new JTextArea();
        stackArea.setEditable(false);
        stackArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        frame.add(new JScrollPane(stackArea), BorderLayout.CENTER);

        frame.add(createButtonPanel(), BorderLayout.SOUTH);

        frame.setSize(320, 420);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /* =========================
       BUTTON PANEL
     ========================= */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "+",
                "0", ".", "=", "-",
                "C", "Exit"
        };

        for (String label : buttons) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.addActionListener(new ButtonClickListener());
            panel.add(button);
        }

        return panel;
    }

    /* =========================
       BUTTON HANDLER
     ========================= */
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String text = ((JButton) e.getSource()).getText();

            switch (text) {
                case "=" -> evaluateInput();
                case "C" -> clearInput();
                case "Exit" -> System.exit(0);
                default -> updateInputField(text);
            }
        }
    }

    /* =========================
       LOGIC METHODS
     ========================= */
    private void evaluateInput() {
        String input = inputField.getText();

        if (input.isEmpty()) {
            showMessage("Enter a number or operator first.");
            return;
        }

        try {
            // Try parsing number
            double value = Double.parseDouble(input);
            stack.push(value);
        } catch (NumberFormatException ex) {
            // Treat input as operator
            performOperation(input);
        }

        inputField.setText("");
        updateStackArea();
    }

    private void performOperation(String operator) {
        if (stack.size() < 2) {
            showMessage("Not enough operands in stack.");
            return;
        }

        double b = stack.pop();
        double a = stack.pop();
        double result;

        switch (operator) {
            case "+" -> result = a + b;
            case "-" -> result = a - b;
            case "*" -> result = a * b;
            case "/" -> {
                if (b == 0) {
                    showMessage("Division by zero is not allowed.");
                    stack.push(a);
                    stack.push(b);
                    return;
                }
                result = a / b;
            }
            default -> {
                showMessage("Invalid operator.");
                stack.push(a);
                stack.push(b);
                return;
            }
        }

        stack.push(result);
    }

    /* =========================
       HELPER METHODS
     ========================= */
    private void clearInput() {
        inputField.setText("");
    }

    private void updateInputField(String text) {
        inputField.setText(inputField.getText() + text);
    }

    private void updateStackArea() {
        StringBuilder sb = new StringBuilder("Stack (Top → Bottom)\n-------------------\n");
        for (int i = stack.size() - 1; i >= 0; i--) {
            sb.append(stack.get(i)).append("\n");
        }
        stackArea.setText(sb.toString());
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(null, msg);
    }
}
