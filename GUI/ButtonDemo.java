package GUI;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class ButtonDemo extends JFrame implements ActionListener {
    JLabel jmessage;
    JTextField jfld = new JTextField("0",5);

    ButtonDemo(){
        setSize(300,300);
        setLayout(new FlowLayout());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton jbtn1 = new JButton("Increment");
        JButton jbtn2 = new JButton("Quit");
        jbtn1.addActionListener(this);
        jbtn2.addActionListener(this);
        JLabel jlab = new JLabel("Number");

        add(jlab);
        add(jfld);
        add(jbtn1);
        add(jbtn2);

        jmessage= new JLabel("Press a Button ....");
        add(jmessage);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getActionCommand().equals("Increment")){
            jmessage.setText("Increment pressed");
            int n = Integer.parseInt(jfld.getText());
            n++;
            jfld.setText(Integer.toString(n));
        }else if(ae.getActionCommand().equals("Quit")){
            jmessage.setText("Quit Pressed");
            System.exit(0);
        }
    }

    public static void main(String[] args){
        new ButtonDemo();
    }
}
