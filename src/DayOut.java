import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DayOut {

    public DayOut() {

        JFrame f = new JFrame("Enter Day Out");
        f.setSize(400, 300);
        f.setLayout(null);

        JLabel l1 = new JLabel("Student ID:");
        l1.setBounds(30, 30, 120, 30);
        JTextField t1 = new JTextField();
        t1.setBounds(170, 30, 150, 30);

        JLabel l2 = new JLabel("Out Date (yyyy-mm-dd):");
        l2.setBounds(30, 80, 180, 30);
        JTextField t2 = new JTextField();
        t2.setBounds(210, 80, 120, 30);

        JLabel l3 = new JLabel("In Date (yyyy-mm-dd):");
        l3.setBounds(30, 130, 180, 30);
        JTextField t3 = new JTextField();
        t3.setBounds(210, 130, 120, 30);

        JButton save = new JButton("Save");
        save.setBounds(130, 190, 120, 40);

        f.add(l1); f.add(t1);
        f.add(l2); f.add(t2);
        f.add(l3); f.add(t3);
        f.add(save);

        save.addActionListener(e -> {
            try {
                String id = t1.getText();
                LocalDate outDate = LocalDate.parse(t2.getText());
                LocalDate inDate = LocalDate.parse(t3.getText());

                long days = ChronoUnit.DAYS.between(outDate, inDate);

                if (days <= 0) {
                    JOptionPane.showMessageDialog(null, "Invalid dates");
                    return;
                }

                Connection con = DB.getConnection();


                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO dayout (student_id, out_date, in_date) VALUES (?, ?, ?)"
                );

                ps.setString(1, id);
                ps.setString(2, t2.getText());
                ps.setString(3, t3.getText());

                ps.executeUpdate();
                con.close();

                JOptionPane.showMessageDialog(null, "Added " + days + " days");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error occurred");
            }
        });

        f.setVisible(true);
    }
}
