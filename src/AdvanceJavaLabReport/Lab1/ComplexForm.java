package AdvanceJavaLabReport.Lab1;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class ComplexForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("User Form");
        frame.setSize(400, 500);
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 100, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 30, 150, 25);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(30, 70, 100, 25);
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        male.setBounds(150, 70, 70, 25);
        female.setBounds(230, 70, 80, 25);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JLabel hobbyLabel = new JLabel("Hobbies:");
        hobbyLabel.setBounds(30, 110, 100, 25);
        JCheckBox reading = new JCheckBox("Reading");
        JCheckBox traveling = new JCheckBox("Traveling");
        reading.setBounds(150, 110, 80, 25);
        traveling.setBounds(230, 110, 100, 25);

        JLabel countryLabel = new JLabel("Country:");
        countryLabel.setBounds(30, 150, 100, 25);
        String[] countries = {"Nepal", "India", "USA", "UK"};
        JComboBox<String> countryBox = new JComboBox<>(countries);
        countryBox.setBounds(150, 150, 100, 25);

        JLabel bioLabel = new JLabel("Bio:");
        bioLabel.setBounds(30, 190, 100, 25);
        JTextArea bioArea = new JTextArea();
        bioArea.setBounds(150, 190, 150, 80);

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(50, 300, 100, 30);

        JButton viewButton = new JButton("View Data");
        viewButton.setBounds(200, 300, 120, 30);

        frame.add(nameLabel); frame.add(nameField);
        frame.add(genderLabel); frame.add(male); frame.add(female);
        frame.add(hobbyLabel); frame.add(reading); frame.add(traveling);
        frame.add(countryLabel); frame.add(countryBox);
        frame.add(bioLabel); frame.add(bioArea);
        frame.add(submitButton); frame.add(viewButton);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Submit Button Action
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "";
                String hobbies = "";
                if (reading.isSelected()) hobbies += "Reading ";
                if (traveling.isSelected()) hobbies += "Traveling";
                String country = (String) countryBox.getSelectedItem();
                String bio = bioArea.getText();

                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/user_form_db", "root", "123diwash!@#");
                    String query = "INSERT INTO user_info (name, gender, hobbies, country, bio) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement pst = con.prepareStatement(query);
                    pst.setString(1, name);
                    pst.setString(2, gender);
                    pst.setString(3, hobbies);
                    pst.setString(4, country);
                    pst.setString(5, bio);

                    int result = pst.executeUpdate();
                    if (result > 0) {
                        JOptionPane.showMessageDialog(frame, "Data Saved Successfully");
                    }
                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                }
            }
        });

        // View Data Button Action
        viewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame viewFrame = new JFrame("User Data");
                viewFrame.setSize(600, 400);

                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/user_form_db", "root", "123diwash!@#");

                    String query = "SELECT * FROM user_info";
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery(query);

                    // Get column count
                    ResultSetMetaData rsmd = rs.getMetaData();
                    int colCount = rsmd.getColumnCount();

                    // Get column names
                    String[] columnNames = new String[colCount];
                    for (int i = 1; i <= colCount; i++) {
                        columnNames[i - 1] = rsmd.getColumnName(i);
                    }

                    // Get rows
                    rs.last();
                    int rowCount = rs.getRow();
                    rs.beforeFirst();

                    String[][] data = new String[rowCount][colCount];
                    int rowIndex = 0;
                    while (rs.next()) {
                        for (int col = 1; col <= colCount; col++) {
                            data[rowIndex][col - 1] = rs.getString(col);
                        }
                        rowIndex++;
                    }

                    JTable table = new JTable(data, columnNames);
                    JScrollPane scrollPane = new JScrollPane(table);
                    viewFrame.add(scrollPane);
                    viewFrame.setVisible(true);

                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                }
            }
        });
    }
}
