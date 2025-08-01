package exceptionhandling;

public class exception {
    public static void main(String[] args) {
        String s1 = null;
        try {
            System.out.println(s1.length());

        }
        catch (NullPointerException n1){
            System.out.println(n1.getMessage());

        }
        try {
            System.out.println(7/0);
        }
        catch (ArithmeticException a1){
            System.out.println(a1.getMessage());

        }
        System.out.println("a");


        System.out.println("y");
    }
}
