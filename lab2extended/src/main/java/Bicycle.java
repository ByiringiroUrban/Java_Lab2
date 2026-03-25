import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Bicycle extends JFrame {

    private JLabel startLabel, endLabel, totalLabel, amountLabel;
    private JTextField startField, endField, totalField, amountField;
    private JButton calculateButton, saveButton, updateButton, deleteButton, exitButton;

    public Bicycle() {
        setTitle("Bicycle Rental Program");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        startLabel = new JLabel("Start Time (0-23):");
        endLabel = new JLabel("End Time (1-24):");
        totalLabel = new JLabel("Total Hours:");
        amountLabel = new JLabel("Amount (RWF):");

        startField = new JTextField();
        endField = new JTextField();
        totalField = new JTextField();
        totalField.setEditable(false);
        amountField = new JTextField();
        amountField.setEditable(false);

        calculateButton = new JButton("Calculate");
        saveButton = new JButton("Save");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        exitButton = new JButton("Exit");

        startLabel.setBounds(20, 20, 150, 25);
        startField.setBounds(180, 20, 150, 25);
        endLabel.setBounds(20, 50, 150, 25);
        endField.setBounds(180, 50, 150, 25);
        totalLabel.setBounds(20, 80, 150, 25);
        totalField.setBounds(180, 80, 150, 25);
        amountLabel.setBounds(20, 110, 150, 25);
        amountField.setBounds(180, 110, 150, 25);

        calculateButton.setBounds(20, 150, 100, 25);
        saveButton.setBounds(130, 150, 80, 25);
        updateButton.setBounds(220, 150, 80, 25);
        deleteButton.setBounds(310, 150, 80, 25);
        exitButton.setBounds(150, 190, 100, 25);

        add(startLabel); add(startField);
        add(endLabel); add(endField);
        add(totalLabel); add(totalField);
        add(amountLabel); add(amountField);
        add(calculateButton); add(saveButton);
        add(updateButton); add(deleteButton); add(exitButton);

        calculateButton.addActionListener(e -> calculateAmount());
        saveButton.addActionListener(e -> saveToDatabase());
        updateButton.addActionListener(e -> updateDatabase());
        deleteButton.addActionListener(e -> deleteFromDatabase());
        exitButton.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void calculateAmount() {
        try {
            int start = Integer.parseInt(startField.getText());
            int end = Integer.parseInt(endField.getText());

            if(start < 0 || start > 23 || end < 1 || end > 24 || start >= end) {
                JOptionPane.showMessageDialog(this, "Invalid time range!");
                return;
            }

            int totalHours = end - start;
            int amount = 0;

            for(int hour = start; hour < end; hour++) {
                if((hour >= 0 && hour < 7) || (hour >= 21 && hour < 24)) amount += 500;
                else if((hour >= 7 && hour < 14) || (hour >= 19 && hour < 21)) amount += 1000;
                else if(hour >= 14 && hour < 19) amount += 1500;
            }

            totalField.setText(String.valueOf(totalHours));
            amountField.setText(String.valueOf(amount));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid integers for time!");
        }
    }

    private Connection connectDB() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/mushroo","root","");
    }

    private void saveToDatabase() {
        try(Connection conn = connectDB();
            PreparedStatement pst = conn.prepareStatement(
                "INSERT INTO bicycle_rentals (start_time,end_time,total_hours,amount) VALUES (?,?,?,?)")) {
            
            pst.setInt(1, Integer.parseInt(startField.getText()));
            pst.setInt(2, Integer.parseInt(endField.getText()));
            pst.setInt(3, Integer.parseInt(totalField.getText()));
            pst.setInt(4, Integer.parseInt(amountField.getText()));

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Saved to database!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void updateDatabase() {
        String id = JOptionPane.showInputDialog("Enter ID to update:");
        try(Connection conn = connectDB();
            PreparedStatement pst = conn.prepareStatement(
                "UPDATE bicycle_rentals SET start_time=?, end_time=?, total_hours=?, amount=? WHERE id=?")) {

            pst.setInt(1, Integer.parseInt(startField.getText()));
            pst.setInt(2, Integer.parseInt(endField.getText()));
            pst.setInt(3, Integer.parseInt(totalField.getText()));
            pst.setInt(4, Integer.parseInt(amountField.getText()));
            pst.setInt(5, Integer.parseInt(id));

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Updated successfully!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void deleteFromDatabase() {
        String id = JOptionPane.showInputDialog("Enter ID to delete:");
        try(Connection conn = connectDB();
            PreparedStatement pst = conn.prepareStatement("DELETE FROM bicycle_rentals WHERE id=?")) {
            
            pst.setInt(1, Integer.parseInt(id));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Deleted successfully!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Bicycle();
    }
}