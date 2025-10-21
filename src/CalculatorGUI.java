import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {

    private JTextField display;
    private StringBuilder currentInput;
    private double result;
    private String operator;
    private boolean startNewNumber;

    public CalculatorGUI() {
        setTitle("Advanced Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        currentInput = new StringBuilder();
        operator = "";
        result = 0;
        startNewNumber = true;

        // Display field
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C", "%", "^", "Exit"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if ("0123456789.".contains(cmd)) {
            if (startNewNumber) {
                currentInput.setLength(0);
                startNewNumber = false;
            }
            currentInput.append(cmd);
            display.setText(currentInput.toString());
        } else if (cmd.equals("C")) {
            currentInput.setLength(0);
            display.setText("");
            result = 0;
            operator = "";
            startNewNumber = true;
        } else if (cmd.equals("Exit")) {
            System.exit(0);
        } else if (cmd.equals("=")) {
            calculate(Double.parseDouble(currentInput.toString()));
            operator = "";
            startNewNumber = true;
        } else { // Operator
            if (!operator.isEmpty()) {
                calculate(Double.parseDouble(currentInput.toString()));
            } else {
                result = Double.parseDouble(currentInput.toString());
            }
            operator = cmd;
            startNewNumber = true;
        }
    }

    private void calculate(double number) {
        switch (operator) {
            case "+": result += number; break;
            case "-": result -= number; break;
            case "*": result *= number; break;
            case "/": 
                if (number != 0) result /= number; 
                else JOptionPane.showMessageDialog(this, "Cannot divide by zero!"); 
                break;
            case "%": result %= number; break;
            case "^": result = Math.pow(result, number); break;
            case "": result = number; break;
        }
        display.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorGUI());
    }
}