import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Mushroon extends JFrame {

    private JLabel questionLabel, nameLabel;
    private JTextField nameField;
    private JCheckBox gillsBox, forestBox, ringBox, convexBox;
    private JButton identifyButton, saveButton, updateButton, deleteButton, exitButton;

    public Mushroon() {
        setTitle("Mushroom Identification");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        questionLabel = new JLabel("Select characteristics of your mushroom:");
        questionLabel.setBounds(20, 20, 350, 25);

        gillsBox = new JCheckBox("Has gills?");
        gillsBox.setBounds(20, 50, 150, 25);

        forestBox = new JCheckBox("Grows in forest?");
        forestBox.setBounds(20, 80, 150, 25);

        ringBox = new JCheckBox("Has a ring?");
        ringBox.setBounds(20, 110, 150, 25);

        convexBox = new JCheckBox("Has convex cup?");
        convexBox.setBounds(20, 140, 150, 25);

        nameLabel = new JLabel("Mushroom Name:");
        nameLabel.setBounds(20, 180, 150, 25);
        nameField = new JTextField();
        nameField.setBounds(150, 180, 200, 25);
        nameField.setEditable(false);

        identifyButton = new JButton("Identify");
        identifyButton.setBounds(20, 220, 100, 25);
        saveButton = new JButton("Save");
        saveButton.setBounds(130, 220, 80, 25);
        updateButton = new JButton("Update");
        updateButton.setBounds(220, 220, 80, 25);
        deleteButton = new JButton("Delete");
        deleteButton.setBounds(310, 220, 80, 25);
        exitButton = new JButton("Exit");
        exitButton.setBounds(150, 260, 100, 25);

        add(questionLabel);
        add(gillsBox); add(forestBox); add(ringBox); add(convexBox);
        add(nameLabel); add(nameField);
        add(identifyButton); add(saveButton); add(updateButton);
        add(deleteButton); add(exitButton);

        identifyButton.addActionListener(e -> identifyMushroom());
        saveButton.addActionListener(e -> saveToDatabase());
        updateButton.addActionListener(e -> updateDatabase());
        deleteButton.addActionListener(e -> deleteFromDatabase());
        exitButton.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void identifyMushroom() {
        boolean gills = gillsBox.isSelected();
        boolean forest = forestBox.isSelected();
        boolean ring = ringBox.isSelected();
        boolean convex = convexBox.isSelected();

        String mushroom = "Unknown";

        if(!gills && !forest && !ring && convex) mushroom = "Pied Bleu";
        else if(gills && !forest && ring && convex) mushroom = "Agaric Jaunissant";
        else if(gills && forest && ring && convex) mushroom = "Amanite tue-mouche";
        else if(gills && forest && !ring && !convex) mushroom = "Cepe de bordeau";
        else if(gills && !forest && ring && !convex) mushroom = "Coprin chevelu";
        else if(!gills && forest && !ring && !convex) mushroom = "Girolle";

        nameField.setText(mushroom);
        JOptionPane.showMessageDialog(this, "Mushroom identified: " + mushroom);
    }

    private Connection connectDB() throws SQLException {
        try {
            // Ensures DriverManager can find the PostgreSQL driver.
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL JDBC driver not found in classpath. "
                    + "Make sure you run using Maven dependencies.", e);
        }
        return DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/mushroom_db?sslmode=disable",
            "postgres","urban"
        );
    }

    private void saveToDatabase() {
        try(Connection conn = connectDB();
            PreparedStatement pst = conn.prepareStatement(
                "INSERT INTO mushrooms (name,gills,forest,ring,convex) VALUES (?,?,?,?,?)")) {

            pst.setString(1, nameField.getText());
            pst.setBoolean(2, gillsBox.isSelected());
            pst.setBoolean(3, forestBox.isSelected());
            pst.setBoolean(4, ringBox.isSelected());
            pst.setBoolean(5, convexBox.isSelected());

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
                "UPDATE mushrooms SET name=?, gills=?, forest=?, ring=?, convex=? WHERE id=?")) {

            pst.setString(1, nameField.getText());
            pst.setBoolean(2, gillsBox.isSelected());
            pst.setBoolean(3, forestBox.isSelected());
            pst.setBoolean(4, ringBox.isSelected());
            pst.setBoolean(5, convexBox.isSelected());
            pst.setInt(6, Integer.parseInt(id));

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Updated successfully!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void deleteFromDatabase() {
        String id = JOptionPane.showInputDialog("Enter ID to delete:");
        try(Connection conn = connectDB();
            PreparedStatement pst = conn.prepareStatement("DELETE FROM mushrooms WHERE id=?")) {

            pst.setInt(1, Integer.parseInt(id));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Deleted successfully!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Mushroon();
    }
}