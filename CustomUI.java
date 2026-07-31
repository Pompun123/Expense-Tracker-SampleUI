import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
public class CustomUI {
    private static ArrayList<String> expenseName = new ArrayList<>();
    private static ArrayList<Double> expenseAmounts = new ArrayList<>();

    public static void main(String[] args) {
        JFrame window = new JFrame("Expense Tracker");
        window.setSize(400, 400);
        window.setLayout(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);

        JLabel namelabel = new JLabel("Enter Expense : ");
        namelabel.setBounds(10, 10, 100, 15);
        window.add(namelabel);

        JTextField nameInput = new JTextField();
        nameInput.setBounds(100, 10, 200, 20);
        window.add(nameInput);

        JLabel amountJLabel = new JLabel("Enter Amount(Baht) : ");
        amountJLabel.setBounds(10, 35, 150, 15);
        window.add(amountJLabel);
        
        JTextField amountInput = new JTextField();
        amountInput.setBounds(130, 35, 170, 20);
        window.add(amountInput);

        JButton okButton = new JButton("Save Expense");
        okButton.setBounds(100, 60, 120, 20);
        window.add(okButton);

        JLabel listLabel = new JLabel("----All Expense----");
        listLabel.setBounds(10, 75, 300, 30);
        window.add(listLabel);

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(10, 115, 320, 200);
        window.add(scrollPane);

        okButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String data = nameInput.getText();
                } catch (Exception f) {
                    // TODO: handle exception   
                }
            }
        });
    }
}
