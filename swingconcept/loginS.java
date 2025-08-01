package swingconcept;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class loginS extends JFrame{
    JLabel l1,l2,l3,l4,l0;

    JTextField t1 ;
    JPasswordField t2;
    JButton b1,b2,b3;

    loginS(String s1){
      super(s1);
    }
    loginS(){

    }
    void setcomponents(){
        l0= new JLabel();
        ImageIcon p1 = new ImageIcon("C:/Users/Acs/Pictures/d6a692fc1e0489955e2b4ed4ae742c76.jpg");
        l0.setIcon(p1);

//        Cursor c1 = new Cursor(Cursor.CROSSHAIR_CURSOR);

        Cursor c1 = new Cursor(Cursor.HAND_CURSOR);
        Cursor c2 = new Cursor(Cursor.WAIT_CURSOR);

        Font f1= new Font("Times New Roman", Font.BOLD ,26);
        Font f2 = new Font("callibri", Font.ITALIC,22);
       l1 = new JLabel("welcome to coding seekho");
       l1.setForeground(Color.RED);
        l1.setFont(f1);

       l2 = new JLabel("Username");
       l2.setFont(f2);
       l2.setCursor(c2);
       l3 = new JLabel("Password");
       l3.setFont(f2);
       l3.setForeground(Color.BLUE);
       l4 = new JLabel();
       t1 = new JTextField();
       t2 = new JPasswordField();
       b1 = new JButton("login");
       b1.setBackground(Color.blue);
//       b1.setBackground(Color.PINK);
       b1.setCursor(c1);
       b1.setForeground(Color.WHITE);

       b2 = new JButton("Autofill");
        b2.setBackground(Color.blue);
        b2.setForeground(Color.WHITE);
       b3 =new JButton("add");



       setLayout(null);
//       add(l0);
       add(l1);
       add(l2);
        add(l3);
        add(l4);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        add(b3);
l0.setBounds(100, 200, 500, 500);
        l1.setBounds(100, 50,300, 30);
        l2.setBounds(100, 200,300, 30);
        l3.setBounds(100, 350,100, 30);
        l4.setBounds(100, 550,500, 30);
        t1.setBounds(350, 200,100, 30);
        t2.setBounds(350, 350,100, 30);

        b1.setBounds(200, 450,100, 30);
        b2.setBounds(400, 450,100, 30);
        b3.setBounds(500 , 550, 100, 30);

        b1.addActionListener(new log());
        b2.addActionListener(new clear());
        b3.addActionListener(new Add());
        l2.addMouseListener(new MouseL());







    }
    class MouseL implements MouseListener{
        @Override
        public void mouseExited(MouseEvent e1) {

        }

        @Override
        public void mouseClicked(MouseEvent e1) {


        }

        @Override
        public void mouseEntered(MouseEvent e1) {
//            l2.setForeground(Color.GREEN);


        }

        @Override
        public void mousePressed(MouseEvent e1) {
            l2.setText("");

        }

        @Override
        public void mouseReleased(MouseEvent e1) {
//            l2.setForeground(Color.BLACK);
            l2.setText("username");


        }
    }
    public static void main(String[] args) {

//        JFrame j1 = new JFrame("welcome to facebook");
//        j1.setSize(500,500); //size of screen
//        j1.setVisible(true); //screen must visible default is false
//        j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // exit on close
        loginS s1 = new loginS("welcom to coding seeekho");
        s1.setVisible(true);
        s1.setSize(700,700);
        s1.setcomponents();
        s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    class log implements ActionListener {
        public void actionPerformed(ActionEvent e1){
            String s1 = t1.getText();
            String s2 = t2.getText();
            if(s1.equals("coding") && s2.equals("seekho") ){
                JOptionPane.showMessageDialog(null,"login successful");
                l4.setText("login successful");
            }
            else {
                JOptionPane.showMessageDialog(null,"login unsuccesful");
            }

        }
    }
    class clear implements ActionListener{
        public void actionPerformed(ActionEvent e1){
            t1.setText("");
            t2.setText("");
        }
    }
    class Add implements ActionListener{
        public void actionPerformed(ActionEvent e3) {
            try {
                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());
                int c = a+b;
                l4.setText("addition is "+c);
            }
            catch (Exception e2){
                l4.setText("please enter numbers only");
            }

        }

    }
}
