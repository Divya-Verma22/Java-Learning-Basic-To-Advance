import java.util.Scanner;

public class arrayinjava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number seperted by spaces:  ");
        String input = sc.nextLine();
        String[] number = input.split(" ");
        int sum = 0;
        for (int i = 0; i < number.length; i++) {
            String num = number[i];
            sum += Integer.parseInt(num);

        }
        double average = sum/ number.length;



        System.out.println("average is " +average);







    }
}
