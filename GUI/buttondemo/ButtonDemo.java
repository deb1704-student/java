package GUI.buttondemo;

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame implements ActionListener{
    int count=0;
    Label l;
    Button b;

    public MyFrame(){
        super("My Button demo");
        setLayout(new FlowLayout());
        l= new Label("    "+count);

        b=new Button("Click me");
        b.addActionListener(this);
        add(l);
        add(b);

    }

    public void actionPerformed(ActionEvent e){
        count++;
        l.setText("    "+count);
    }
}

public class ButtonDemo {

    public static void main(String args[]){
        MyFrame f=new MyFrame();
        f.setSize(400,400);
        f.setVisible(true);
    }
}
