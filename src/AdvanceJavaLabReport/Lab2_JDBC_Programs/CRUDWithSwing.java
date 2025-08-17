package AdvanceJavaLabReport.Lab2_JDBC_Programs;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CRUDWithSwing extends JFrame {
    private JTextField idField, nameField, ageField;
    private DefaultTableModel tableModel;
    private JTable table;
    private Connection conn;

    public CRUDWithSwing() {
        setTitle("CRUD with Swing and JTable");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 400);

        // Connect to database
        connectToDatabase();

        // Top Panel for inputs
        JPanel topPanel = new JPanel(new GridLayout(4, 2));
        topPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        topPanel.add(idField);

        topPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        topPanel.add(nameField);

        topPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        topPanel.add(ageField);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> insertData());
        topPanel.add(addButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteData());
        topPanel.add(deleteButton);

        add(topPanel, BorderLayout.NORTH);

        // Table to show data
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Age"}, 0);
        table = new JTable(tableModel);
        loadTableData();
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void connectToDatabase() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:sample.db");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY, name TEXT, age INTEGER)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void insertData() {
        try {
            String sql = "INSERT INTO users (name, age) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nameField.getText());
            pstmt.setInt(2, Integer.parseInt(ageField.getText()));
            pstmt.executeUpdate();
            loadTableData();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void deleteData() {
        try {
            String sql = "DELETE FROM users WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(idField.getText()));
            pstmt.executeUpdate();
            loadTableData();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadTableData() {
        try {
            tableModel.setRowCount(0);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            while (rs.next()) {
                tableModel.addRow(new Object[]{rs.getInt("id"), rs.getString("name"), rs.getInt("age")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CRUDWithSwing().setVisible(true));
    }
}
