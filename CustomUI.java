import javax.swing.*;
import java.awt.event.*;
import java.util.*;
public class CustomUI {
    private static ArrayList<String> expenseName = new ArrayList<>();
    private static ArrayList<Double> expenseAmounts = new ArrayList<>();

    public static void main(String[] args) {
        JFrame window = new JFrame("Expense Tracker");
        window.setSize(500, 500);
        window.setLayout(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);

        JLabel namelabel = new JLabel("Enter Expense : ");
        namelabel.setBounds(10, 10, 100, 15);
        window.add(namelabel);

        JTextField nameInput = new JTextField();
        nameInput.setBounds(100, 10, 240, 20);
        window.add(nameInput);

        JLabel amountJLabel = new JLabel("Enter Amount(Baht) : ");
        amountJLabel.setBounds(10, 35, 150, 15);
        window.add(amountJLabel);
        
        JTextField amountInput = new JTextField();
        amountInput.setBounds(130, 35, 210, 20);
        window.add(amountInput);

        JButton okButton = new JButton("Save Expense");
        okButton.setBounds(100, 60, 120, 20);
        window.add(okButton);

        JButton clearButton = new JButton("Clear all ");
        clearButton.setBounds(230, 60, 120, 20);
        window.add(clearButton);

        JLabel listLabel = new JLabel("----All Expense----");
        listLabel.setBounds(10, 95, 300, 30);
        window.add(listLabel);

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(10, 135, 320, 200);
        window.add(scrollPane);

        okButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    //ดึงข้อมูลจากช่องกรอก UI
                    String name = nameInput.getText();
                    double amount = Double.parseDouble(amountInput.getText());
                    //เอาใส่ใน ArrayList
                    expenseName.add(name);
                    expenseAmounts.add(amount);
                    //Clear data and wait for next list
                    nameInput.setText("");
                    amountInput.setText("");
                    //ส่วนการคำนวณ
                    String allOutput = ""; //ตัวแปรพักข้อความ
                    double total = 0;

                    for (int i = 0; i < expenseName.size(); i++) {
                        allOutput += (i+1) + ". "+ expenseName.get(i) + " : " + expenseAmounts.get(i) + " Baht\n";
                        total += expenseAmounts.get(i);
                    }
                    allOutput += "---------------------------------------\n";
                    allOutput += "Total: " + total + " Baht";

                    displayArea.setText(allOutput);

                } catch (Exception f) {
                    displayArea.setText("Error: Please enter a valid number for amount!");
                }
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                expenseName.clear();
                expenseAmounts.clear();

                nameInput.setText("");
                amountInput.setText("");
                displayArea.setText("All List is clear.");

                // throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
            }
            
        });
    }
}
