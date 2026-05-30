import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import database.DatabaseManager; 

public class RegistrationSystem {
    public static void main(String[] args) {
        // የዳታቤዝ ግንኙነት መጀመር
        DatabaseManager.connect();

        JFrame frame = new JFrame("Student Registration System");
        frame.setLayout(new GridLayout(4, 2));

        JTextField nameField = new JTextField();
        JTextField idField = new JTextField();
        JTextField deptField = new JTextField();
        JButton registerButton = new JButton("Register Student");

        frame.add(new JLabel(" Name:")); frame.add(nameField);
        frame.add(new JLabel(" ID:")); frame.add(idField);
        frame.add(new JLabel(" Department:")); frame.add(deptField);
        frame.add(registerButton);

        // የምዝገባ ተግባር
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String id = idField.getText();
                String dept = deptField.getText();

                try {
                    Connection conn = DriverManager.getConnection("jdbc:sqlite:students.db");
                    String sql = "INSERT INTO students(id, name, dept) VALUES(?,?,?)";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setString(1, id);
                    pstmt.setString(2, name);
                    pstmt.setString(3, dept);
                    pstmt.executeUpdate();
                    JOptionPane.showMessageDialog(frame, "Student Registered Successfully!");
                    conn.close();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                }
            }
        });

        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}