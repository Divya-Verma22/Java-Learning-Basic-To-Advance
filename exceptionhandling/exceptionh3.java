package exceptionhandling;

public class exceptionh3 {
    public static void main(String[] args) {
        int cb = 6000;
        int wb = 12000;
        try{
            if(cb<wb){
                throw new ArithmeticException("insufficient balance.");
            }
            cb = cb - wb;
            System.out.println("transaction successful");
            System.out.println("current balance "+cb);

        }
        catch(ArithmeticException e1){
            System.out.println(e1.getMessage());
            System.out.println("current balance"+cb);
        }

    }
}
