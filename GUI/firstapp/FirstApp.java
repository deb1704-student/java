package GUI.firstapp;

import java.awt.*;
/*class MyFrame extends Frame{
    Label l;
    TextField tf;
    Button b;

    public MyFrame(){
        super("My first app");
        setLayout(new FlowLayout());
        l= new Label("Name:");
        tf=new TextField(20);
        b=new Button("Click me");
        add(l);
        add(tf);
        add(b);
    }
}*/

/*public class FirstApp {

    public static void main(String args[]){
        //
        Frame f=new Frame("My first app");
        f.setLayout(new FlowLayout());

        Button b=new Button("Click me");
        Label l=new Label("Name:");
        TextField t=new TextField(20);
        f.add(l);
        f.add(t);
        f.add(b);
        f.setSize(400,400);
        f.setVisible(true);
        //

        MyFrame f=new MyFrame();
        f.setSize(400,400);
        f.setVisible(true);
    }
}*/

public class FirstApp extends Frame {
    Label l;
    TextField tf;
    Button b;

    public FirstApp() {
        super("My first app");
        setLayout(new FlowLayout());
        l = new Label("Name:");
        tf = new TextField(20);
        b = new Button("Click me");
        add(l);
        add(tf);
        add(b);
    }

    public static void main(String[] args) {
        FirstApp f = new FirstApp();
        f.setSize(400, 400);
        f.setVisible(true);
    }
}
