package threadsych;

import java.util.Scanner;

class account{
    int bal;
    account(int b){
        bal=b;
    }
    boolean issufficientbal(int w){
        if(bal>w){
            return true;
        }
        else {
            return false;
        }

    }
   void withdraw(int amt, String g1){
        bal=bal-amt;
        System.out.println(g1+"transaction succesful.");
        System.out.println(g1+"current balance is "+bal);
    }

}
class customer implements Runnable{
    account x1;
    String m1;
    customer(account j1, String h1){
        x1= j1;
        m1=h1;
    }

    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);
        synchronized (x1) {
            System.out.println("enter amount to withdraw  " + m1 + ":");
            int amt = sc.nextInt();
            if (x1.issufficientbal(amt)) {
                x1.withdraw(amt, m1);
            } else {
                System.out.println("insufficient balance");
            }
        }
    }
}
public class threadsyn {
    public static void main(String[] args) {
        account a1 =new account(5000);
        customer c1 = new customer(a1,"amit");
        customer c2 = new customer(a1, "sumit");
        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        t1.start();
        t2.start();


    }

}
