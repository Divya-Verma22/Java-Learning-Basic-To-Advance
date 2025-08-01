package multi;


class process3 extends Thread{
    public void run() {
        int i;
        for (i = 1; i <= 10; i++) {
            System.out.println("process3 :  " + i);
        }
    }


}
class process4 extends Thread{
    public void run(){
        int i;
        for( i = 1; i<= 10; i++) {
            System.out.println("process4 :  " + i);
        }
    }

}
class threadclass {
    public static void main(String[] args) {
        process3 p3 = new process3();
        process4 p4 = new process4();
p3.start();
p4.start();


    }


}
