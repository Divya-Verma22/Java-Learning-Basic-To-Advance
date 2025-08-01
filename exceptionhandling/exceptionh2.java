package exceptionhandling;

public class exceptionh2 {
    public static void main(String[] args) {
        String s1 = null;
        System.out.println("a");
        try{
            System.out.println(s1.length());
        }
        catch (ArithmeticException e1){

        }
        finally {
            System.out.println("B");
        }
    }
}
