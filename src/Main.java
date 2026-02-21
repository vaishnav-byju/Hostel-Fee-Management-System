import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Hostel Fee System");
        frame.setSize(400, 350);
        frame.setLayout(null);

        JButton btn1 = new JButton("Enter Day Out");
        btn1.setBounds(100, 70, 200, 40);

        JButton btn2 = new JButton("Check Fees");
        btn2.setBounds(100, 130, 200, 40);

        JButton btn3 = new JButton("View Records");
        btn3.setBounds(100, 190, 200, 40);

        frame.add(btn1);
        frame.add(btn2);
        frame.add(btn3);

        btn1.addActionListener(e -> new DayOut());
        btn2.addActionListener(e -> new CheckFees());
        btn3.addActionListener(e -> new ViewRecords());

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
