import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class AdmissionCount extends JFrame implements ActionListener {
    JTextField cse, csbs, total;
    JButton submit;

    AdmissionCount() {
        setTitle("Admission Count");
        setSize(300, 200);
        setLayout(null);

        JLabel l1 = new JLabel("CSE:");
        l1.setBounds(30, 20, 100, 25);
        add(l1);

        cse = new JTextField();
        cse.setBounds(130, 20, 100, 25);
        add(cse);

        JLabel l2 = new JLabel("CSBS:");
        l2.setBounds(30, 50, 100, 25);
        add(l2);

        csbs = new JTextField();
        csbs.setBounds(130, 50, 100, 25);
        add(csbs);

        submit = new JButton("Submit");
        submit.setBounds(80, 85, 100, 25);
        add(submit);
        submit.addActionListener(this);

        total = new JTextField();
        total.setBounds(80, 120, 150, 25);
        total.setEditable(false);
        add(total);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(cse.getText());
            int b = Integer.parseInt(csbs.getText());

            if (a < 0 || b < 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter positive counts");
                return;
            }

            total.setText("" + (a + b));

            cse.setEditable(false);
            csbs.setEditable(false);
            submit.setEnabled(false);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid numbers");
        }
    }

    public static void main(String args[]) {
        new AdmissionCount();
    }
}
