import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CheckFees {

    public CheckFees() {

        JFrame f = new JFrame("Check Fees");
        f.setSize(400, 300);
        f.setLayout(null);

        JLabel l1 = new JLabel("Student ID:");
        l1.setBounds(50, 40, 120, 30);
        JTextField t1 = new JTextField();
        t1.setBounds(170, 40, 150, 30);

        JLabel l2 = new JLabel("Month (1-12):");
        l2.setBounds(50, 90, 120, 30);
        JTextField t2 = new JTextField();
        t2.setBounds(170, 90, 150, 30);

        JButton check = new JButton("Check");
        check.setBounds(130, 150, 120, 40);

        f.add(l1); f.add(t1);
        f.add(l2); f.add(t2);
        f.add(check);

        check.addActionListener(e -> {
            try {

                int studentId = Integer.parseInt(t1.getText());
                int month = Integer.parseInt(t2.getText());

                Connection con = DB.getConnection();

                PreparedStatement ps = con.prepareStatement(
                        "SELECT SUM(DATEDIFF(in_date, out_date)) " +
                                "FROM dayout WHERE student_id=? AND MONTH(out_date)=?"
                );

                ps.setInt(1, studentId);
                ps.setInt(2, month);

                ResultSet rs = ps.executeQuery();

                int totalDays = 0;

                if (rs.next()) {
                    totalDays = rs.getInt(1);
                }

                int finalFee = 5000 - (totalDays * 150);

                JOptionPane.showMessageDialog(null,
                        "Total Days Out: " + totalDays +
                                "\nFinal Fee: ₹" + finalFee);

                con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error occurred");
            }
        });

        f.setVisible(true);
    }
}
