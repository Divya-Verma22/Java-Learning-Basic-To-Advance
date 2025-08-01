package digitalclock;

import javax.swing.*;
import java.awt.*;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class clock extends JFrame {
    JLabel l1,l2;
    SimpleDateFormat d1;
    clock(String s1){
        super (s1);

    }
    clock(){}
    void setcomponent() {
        l1= new JLabel();

        setLayout(null);
        add(l1);
        l1.setBounds(100, 200, 200, 50);
        d1 = new SimpleDateFormat("hh:mm:ss a");
        String time = d1.format(Calendar.getInstance().getTime());
        l1.setText(time);


        while (true) {
            time = d1.format(Calendar.getInstance().getTime());
            l1.setText(time);
            try {
                Thread.sleep(1000);
            } catch (Exception e1) {

            }

        }
    }
    public static void main(String[] args) {
        clock d1 = new clock("Digital clock");
        d1.setVisible(true);
        d1.setSize(500,500);
        d1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        d1.setcomponent();





    }
}
