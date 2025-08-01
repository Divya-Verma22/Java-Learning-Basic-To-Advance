package multi;

import java.util.Scanner;

class account {
    int bal;

    account(int b) {
        bal = b;
    }

    public boolean issuffientbal(int wb) {

        if (bal > wb) {
            return true;
        } else {
            return false;
        }
    }

public void withdraw(int wb){
        bal = bal - wb;
    System.out.println("withdraw sucessful");
    System.out.println("current bal "+ bal);
}
    }


class customer implements  Runnable{
    account h1;
    String name;

customer(account g1, String s1){
    h1 = g1;
    name = s1;



}

    @Override
    public void run() {
        synchronized (h1) {
            Scanner sc = new Scanner(System.in);
            System.out.println(name + " ,enter amt to withdraw");
            int amt = sc.nextInt();
            if (h1.issuffientbal(amt)) {
                h1.withdraw(amt);
            } else {
                System.out.println(name+"insufficient balance.");
            }
        }
    }
}

public class MultiT3 {
    public static void main(String[] args) {
        account a1 = new account(1000);
        customer c1 = new customer(a1,"purvak");
        customer c2 = new customer(a1, "priya");
        Thread t1 =new Thread(c1);
        Thread t2 =new Thread(c2);
        t1.start();
        t2.start();

    }
}
