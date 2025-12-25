import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import com.toedter.calendar.JDateChooser;

public class ExpenseTracker {
	public static void main(String[] args) {

		JFrame f = new JFrame("Expense Tracker");
		f.setSize(900, 600);
		f.setLayout(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.getContentPane().setBackground(new Color(230, 230, 250));

		JLabel incomeLabel = new JLabel("Total Income: ₹0");
		incomeLabel.setFont(new Font("Arial", Font.BOLD, 14));
		incomeLabel.setBounds(50, 20, 200, 30);
		f.add(incomeLabel);

		JLabel expenseLabel = new JLabel("Total Expense: ₹0");
		expenseLabel.setFont(new Font("Arial", Font.BOLD, 14));
		expenseLabel.setBounds(300, 20, 200, 30);
		f.add(expenseLabel);

		JLabel balanceLabel = new JLabel("Balance: ₹0");
		balanceLabel.setFont(new Font("Arial", Font.BOLD, 14));
		balanceLabel.setBounds(550, 20, 200, 30);
		f.add(balanceLabel);

		JLabel amountLbl = new JLabel("Amount:");
		amountLbl.setBounds(50, 70, 100, 30);
		f.add(amountLbl);

		JTextField amountField = new JTextField();
		amountField.setBounds(120, 70, 120, 30);
		f.add(amountField);

		JLabel categoryLbl = new JLabel("Category:");
		categoryLbl.setBounds(260, 70, 100, 30);
		f.add(categoryLbl);

		JTextField categoryField = new JTextField();
		categoryField.setBounds(330, 70, 120, 30);
		f.add(categoryField);

		JLabel dateLbl = new JLabel("Date:");
		dateLbl.setBounds(470, 70, 100, 30);
		f.add(dateLbl);

		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(510, 70, 150, 30);
		f.add(dateChooser);

		JLabel descLbl = new JLabel("Description:");
		descLbl.setBounds(680, 70, 100, 30);
		f.add(descLbl);

		JTextField descField = new JTextField();
		descField.setBounds(760, 70, 120, 30);
		f.add(descField);

		JButton addIncomeBtn = new JButton("Add Income");
		JButton addExpenseBtn = new JButton("Add Expense");
		JButton deleteBtn = new JButton("Delete Selected");
		JButton showTotalBtn = new JButton("Show Totals");

		addIncomeBtn.setBounds(150, 120, 150, 35);
		addExpenseBtn.setBounds(320, 120, 150, 35);
		deleteBtn.setBounds(490, 120, 150, 35);
		showTotalBtn.setBounds(660, 120, 150, 35);

		Color buttonColor = new Color(200, 162, 200);
		Color textColor = Color.WHITE;
		addIncomeBtn.setBackground(buttonColor);
		addExpenseBtn.setBackground(buttonColor);
		deleteBtn.setBackground(buttonColor);
		showTotalBtn.setBackground(buttonColor);
		addIncomeBtn.setForeground(textColor);
		addExpenseBtn.setForeground(textColor);
		deleteBtn.setForeground(textColor);
		showTotalBtn.setForeground(textColor);

		f.add(addIncomeBtn);
		f.add(addExpenseBtn);
		f.add(deleteBtn);
		f.add(showTotalBtn);

		String[] columns = { "Type", "Category", "Amount", "Date", "Description" };
		DefaultTableModel model = new DefaultTableModel(columns, 0);
		JTable table = new JTable(model);

		table.setBackground(new Color(216, 191, 216));
		table.setForeground(Color.BLACK);
		table.setSelectionBackground(new Color(186, 85, 211));
		table.setSelectionForeground(Color.WHITE);
		table.setFont(new Font("Arial", Font.PLAIN, 13));
		table.setRowHeight(25);

		JTableHeader header = table.getTableHeader();
		header.setBackground(new Color(186, 85, 211));
		header.setForeground(Color.WHITE);
		header.setFont(new Font("Arial", Font.BOLD, 13));

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(50, 180, 830, 340);
		f.add(scrollPane);

		addIncomeBtn.addActionListener(e -> {
			String type = "Income";
			String category = categoryField.getText();
			String amount = amountField.getText();
			String date = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
			String description = descField.getText();

			if (!amount.isEmpty() && !category.isEmpty()) {
				model.addRow(new Object[] { type, category, amount, date, description });
				amountField.setText("");
				categoryField.setText("");
				((JTextField) dateChooser.getDateEditor().getUiComponent()).setText("");
				descField.setText("");
			} else {
				JOptionPane.showMessageDialog(f, "Please fill in Amount and Category!");
			}
		});

		addExpenseBtn.addActionListener(e -> {
			String type = "Expense";
			String category = categoryField.getText();
			String amount = amountField.getText();
			String date = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
			String description = descField.getText();

			if (!amount.isEmpty() && !category.isEmpty()) {
				model.addRow(new Object[] { type, category, amount, date, description });
				amountField.setText("");
				categoryField.setText("");
				((JTextField) dateChooser.getDateEditor().getUiComponent()).setText("");
				descField.setText("");
			} else {
				JOptionPane.showMessageDialog(f, "Please fill in Amount and Category!");
			}
		});

		deleteBtn.addActionListener(e -> {
			int selectedRow = table.getSelectedRow();
			if (selectedRow != -1) {
				model.removeRow(selectedRow);
			} else {
				JOptionPane.showMessageDialog(f, "Please select a row to delete!");
			}
		});

		showTotalBtn.addActionListener(e -> {
			double totalIncome = 0, totalExpense = 0;

			for (int i = 0; i < model.getRowCount(); i++) {
				String type = model.getValueAt(i, 0).toString();
				double amount;
				try {
					amount = Double.parseDouble(model.getValueAt(i, 2).toString());
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(f, "Invalid amount detected in row " + (i + 1));
					return;
				}

				if (type.equalsIgnoreCase("Income"))
					totalIncome += amount;
				else if (type.equalsIgnoreCase("Expense"))
					totalExpense += amount;
			}

			double balance = totalIncome - totalExpense;
			incomeLabel.setText("Total Income: ₹" + totalIncome);
			expenseLabel.setText("Total Expense: ₹" + totalExpense);
			balanceLabel.setText("Balance: ₹" + balance);
		});

		f.setVisible(true);
	}
}
