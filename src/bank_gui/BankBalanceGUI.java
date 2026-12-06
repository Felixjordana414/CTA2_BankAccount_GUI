package bank_gui;

import javax.swing.*;
import java.awt.*;

public class BankBalanceGUI {
	
	public static void main(String[] args){
		
		
		
		
		GridBagConstraints layoutConst = null;
		
		JFrame mainGui = new JFrame("Felix Banking Application");
		mainGui.setSize(750,400);
		mainGui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainGui.setLocationRelativeTo(null);
		
		String input = JOptionPane.showInputDialog(mainGui, "Enter your initial balance: ");
		double initialBalance = Double.parseDouble(input);
		BankAccount account = new BankAccount(initialBalance);
		
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new GridBagLayout());

		
		JTextField depositField = new JTextField(15);
		JTextField withdrawField = new JTextField(15);
		JTextField balanceField = new JTextField(15);
		balanceField.setEditable(false);
		
		JButton depositButton = new JButton("Click to Deposit");
		JLabel depositLabel = new JLabel("Amount to deposit: ");
		JButton withdrawButton = new JButton("Click to Withdraw");
		JLabel withdrawLabel = new JLabel("Amount to withdraw: ");
		JButton balanceButton = new JButton("Current Balance:");
		
		depositButton.addActionListener(e ->{
			double amount = Double.parseDouble(
				depositField.getText()	
			);
			
			account.deposit(amount);
			
			double currentBalance = account.getBalance();
			
			balanceField.setText(
				String.format("$%.2f", currentBalance)
			);
		});
		
		withdrawButton.addActionListener(e ->{
			double amount = Double.parseDouble(
				withdrawField.getText()
			);
			
			account.withdraw(amount);
			
			double currentBalance = account.getBalance();
			
			balanceField.setText(
				String.format("$%.2f", currentBalance)
			);
		});
		
		balanceButton.addActionListener(e ->{
			double currentBalance = account.getBalance();
			
			balanceField.setText(
				String.format("$%.2f", currentBalance)
			);
		});
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 0;
		layoutConst.gridy = 0;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(depositLabel, layoutConst);
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 1;
		layoutConst.gridy = 0;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(depositField, layoutConst);
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 2;
		layoutConst.gridy = 0;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(depositButton, layoutConst);
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 0;
		layoutConst.gridy = 1;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(withdrawLabel, layoutConst);
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 1;
		layoutConst.gridy = 1;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(withdrawField, layoutConst);
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 2;
		layoutConst.gridy = 1;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(withdrawButton, layoutConst);
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 0;
		layoutConst.gridy = 2;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(balanceButton, layoutConst);
		
		layoutConst = new GridBagConstraints();
		layoutConst.gridx = 1;
		layoutConst.gridy = 2;
		layoutConst.insets = new Insets(10,10,10,10);
		mainPanel.add(balanceField, layoutConst);
		
		mainGui.add(mainPanel);
		mainGui.pack();
		mainGui.setVisible(true);
		
	}
}

