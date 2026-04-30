import javax.swing.*;
import java.sql.*;

public class ExpenseMenuApp {

    static Connection con;

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/expense_db",
                "root",
                "root"
            );

            showMenu();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void showMenu() {
        JFrame frame = new JFrame("Expense Tracker");
        frame.setSize(400, 400);
        frame.setLayout(null);

        JButton addBtn = new JButton("Add Expense");
        JButton viewBtn = new JButton("View Expenses");
        JButton updateBtn = new JButton("Update Expense");
        JButton deleteBtn = new JButton("Delete Expense");

        addBtn.setBounds(100, 50, 200, 30);
        viewBtn.setBounds(100, 100, 200, 30);
        updateBtn.setBounds(100, 150, 200, 30);
        deleteBtn.setBounds(100, 200, 200, 30);

        frame.add(addBtn);
        frame.add(viewBtn);
        frame.add(updateBtn);
        frame.add(deleteBtn);

        frame.setVisible(true);

        addBtn.addActionListener(e -> addExpense());
        viewBtn.addActionListener(e -> viewExpenses());
        updateBtn.addActionListener(e -> updateExpense());
        deleteBtn.addActionListener(e -> deleteExpense());
    }

    static void addExpense() {
        String title = JOptionPane.showInputDialog("Title");
        String amount = JOptionPane.showInputDialog("Amount");
        String category = JOptionPane.showInputDialog("Category");
        String date = JOptionPane.showInputDialog("Date");
        String mode = JOptionPane.showInputDialog("Payment Mode");

        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO expenses(title,amount,category,date,payment_mode) VALUES(?,?,?,?,?)"
            );

            ps.setString(1, title);
            ps.setDouble(2, Double.parseDouble(amount));
            ps.setString(3, category);
            ps.setString(4, date);
            ps.setString(5, mode);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Expense Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void viewExpenses() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM expenses");

            String data = "";

            while (rs.next()) {
                data += rs.getInt("id") + " | "
                      + rs.getString("title") + " | "
                      + rs.getDouble("amount") + " | "
                      + rs.getString("category") + " | "
                      + rs.getString("date") + " | "
                      + rs.getString("payment_mode") + "\n";
            }

            JOptionPane.showMessageDialog(null, data);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void updateExpense() {
        String id = JOptionPane.showInputDialog("Enter ID");
        String title = JOptionPane.showInputDialog("Title");
        String amount = JOptionPane.showInputDialog("Amount");
        String category = JOptionPane.showInputDialog("Category");
        String date = JOptionPane.showInputDialog("Date");
        String mode = JOptionPane.showInputDialog("Payment Mode");

        try {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE expenses SET title=?, amount=?, category=?, date=?, payment_mode=? WHERE id=?"
            );

            ps.setString(1, title);
            ps.setDouble(2, Double.parseDouble(amount));
            ps.setString(3, category);
            ps.setString(4, date);
            ps.setString(5, mode);
            ps.setInt(6, Integer.parseInt(id));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void deleteExpense() {
        String id = JOptionPane.showInputDialog("Enter ID");

        try {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM expenses WHERE id=?"
            );

            ps.setInt(1, Integer.parseInt(id));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}