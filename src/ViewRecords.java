import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewRecords {

    public ViewRecords() {

        JFrame f = new JFrame("All Records");
        f.setSize(600, 400);

        String[] columns = {"Student ID", "Out Date", "In Date", "Days"};

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        f.add(scroll);

        try {

            Connection con = DB.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT student_id, out_date, in_date, " +
                            "DATEDIFF(in_date, out_date) AS days " +
                            "FROM dayout ORDER BY student_id, out_date"
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("student_id"),
                        rs.getDate("out_date"),
                        rs.getDate("in_date"),
                        rs.getInt("days")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        f.setVisible(true);
    }
}
