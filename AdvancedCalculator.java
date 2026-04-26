// AdvancedCalculator.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdvancedCalculator extends JFrame implements ActionListener {
	private JTextField displayField;
	private String currentInput = "";
	private double firstNumber = 0;
	private String operator = "";
	private boolean newInput = true;

	public AdvancedCalculator() {
		setTitle("Кеңейтілген Калькулятор");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(400, 500);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		// Дисплей өрісі
		displayField = new JTextField();
		displayField.setFont(new Font("Arial", Font.BOLD, 24));
		displayField.setHorizontalAlignment(JTextField.RIGHT);
		displayField.setEditable(false);
		add(displayField, BorderLayout.NORTH);

		// Кнопкалар панелі
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new GridLayout(6, 4, 5, 5));

		// Кнопкалардың мәтіндері
		String[] buttons = {
				"7", "8", "9", "/",
				"4", "5", "6", "*",
				"1", "2", "3", "-",
				"0", ".", "=", "+",
				"√", "sin", "cos", "tan",
				"log", "ln", "x²", "C"
		};

		for (String text : buttons) {
			JButton button = new JButton(text);
			button.setFont(new Font("Arial", Font.BOLD, 18));
			button.addActionListener(this);
			buttonPanel.add(button);
		}

		add(buttonPanel, BorderLayout.CENTER);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();

		try {
			// Сандар мен нүкте
			if (command.matches("[0-9]") || command.equals(".")) {
				if (newInput) {
					currentInput = command.equals(".") ? "0." : command;
					newInput = false;
				} else {
					if (command.equals(".") && currentInput.contains(".")) {
						return;
					}
					currentInput += command;
				}
				displayField.setText(currentInput);
			}
			// Операторлар
			else if (command.equals("+") || command.equals("-") ||
					command.equals("*") || command.equals("/")) {
				if (!currentInput.isEmpty()) {
					firstNumber = Double.parseDouble(currentInput);
					operator = command;
					newInput = true;
				}
			}
			// Теңдік
			else if (command.equals("=")) {
				if (!currentInput.isEmpty() && !operator.isEmpty()) {
					double secondNumber = Double.parseDouble(currentInput);
					double result = calculate(firstNumber, secondNumber, operator);
					displayField.setText(String.valueOf(result));
					currentInput = String.valueOf(result);
					operator = "";
					newInput = true;
				}
			}
			// Квадрат түбір
			else if (command.equals("√")) {
				if (!currentInput.isEmpty()) {
					double value = Double.parseDouble(currentInput);
					if (value < 0) {
						displayField.setText("Қате: Теріс санның түбірі!");
					} else {
						double result = Math.sqrt(value);
						displayField.setText(String.valueOf(result));
						currentInput = String.valueOf(result);
						newInput = true;
					}
				}
			}
			// Синус (градуспен)
			else if (command.equals("sin")) {
				if (!currentInput.isEmpty()) {
					double value = Double.parseDouble(currentInput);
					double result = Math.sin(Math.toRadians(value));
					displayField.setText(String.valueOf(result));
					currentInput = String.valueOf(result);
					newInput = true;
				}
			}
			// Косинус
			else if (command.equals("cos")) {
				if (!currentInput.isEmpty()) {
					double value = Double.parseDouble(currentInput);
					double result = Math.cos(Math.toRadians(value));
					displayField.setText(String.valueOf(result));
					currentInput = String.valueOf(result);
					newInput = true;
				}
			}
			// Тангенс
			else if (command.equals("tan")) {
				if (!currentInput.isEmpty()) {
					double value = Double.parseDouble(currentInput);
					double result = Math.tan(Math.toRadians(value));
					displayField.setText(String.valueOf(result));
					currentInput = String.valueOf(result);
					newInput = true;
				}
			}
			// 10 негізіндегі логарифм
			else if (command.equals("log")) {
				if (!currentInput.isEmpty()) {
					double value = Double.parseDouble(currentInput);
					if (value <= 0) {
						displayField.setText("Қате: Логарифм аргументі > 0 болуы керек!");
					} else {
						double result = Math.log10(value);
						displayField.setText(String.valueOf(result));
						currentInput = String.valueOf(result);
						newInput = true;
					}
				}
			}
			// Натурал логарифм
			else if (command.equals("ln")) {
				if (!currentInput.isEmpty()) {
					double value = Double.parseDouble(currentInput);
					if (value <= 0) {
						displayField.setText("Қате: Логарифм аргументі > 0 болуы керек!");
					} else {
						double result = Math.log(value);
						displayField.setText(String.valueOf(result));
						currentInput = String.valueOf(result);
						newInput = true;
					}
				}
			}
			// Квадрат
			else if (command.equals("x²")) {
				if (!currentInput.isEmpty()) {
					double value = Double.parseDouble(currentInput);
					double result = value * value;
					displayField.setText(String.valueOf(result));
					currentInput = String.valueOf(result);
					newInput = true;
				}
			}
			// Тазарту
			else if (command.equals("C")) {
				currentInput = "";
				firstNumber = 0;
				operator = "";
				newInput = true;
				displayField.setText("");
			}
		} catch (NumberFormatException ex) {
			displayField.setText("Қате!");
			currentInput = "";
			newInput = true;
		}
	}

	private double calculate(double a, double b, String op) {
		switch (op) {
			case "+": return a + b;
			case "-": return a - b;
			case "*": return a * b;
			case "/":
				if (b == 0) {
					throw new ArithmeticException("Нөлге бөлу!");
				}
				return a / b;
			default: return 0;
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			AdvancedCalculator calculator = new AdvancedCalculator();
			calculator.setVisible(true);
		});
	}
}