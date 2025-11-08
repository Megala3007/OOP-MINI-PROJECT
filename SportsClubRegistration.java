import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SportsClubRegistration extends JFrame implements ActionListener {
    JTextField nameField, ageField, contactField;
    JComboBox<String> genderBox, sportBox;
    JButton submitButton;

    public SportsClubRegistration() {
        setTitle("Sports Club Registration");
        setSize(400, 300);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Age:"));
        ageField = new JTextField();
        add(ageField);

        add(new JLabel("Gender:"));
        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        add(genderBox);

        add(new JLabel("Sport:"));
        sportBox = new JComboBox<>(new String[]{"Football", "Basketball", "Tennis", "Swimming"});
        add(sportBox);

        add(new JLabel("Contact:"));
        contactField = new JTextField();
        add(contactField);

        submitButton = new JButton("Register");
        submitButton.addActionListener(this);
        add(submitButton);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        int age = Integer.parseInt(ageField.getText());
        String gender = (String) genderBox.getSelectedItem();
        String sport = (String) sportBox.getSelectedItem();
        String contact = contactField.getText();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/SportsClub", "root", "nila@2430");
            String query = "INSERT INTO Members (name, age, gender, sport, contact) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, gender);
            pst.setString(4, sport);
            pst.setString(5, contact);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Registration Successful!");
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new SportsClubRegistration();
    }
}