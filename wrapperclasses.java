public class wrapperclasses {
    public static void main(String[] args) {
       int x = Integer.parseInt("123");
        Integer x1=   Integer.valueOf("10110", 2);
        int y = x1.intValue();

        System.out.println(x);
        System.out.println(y);
        Double z1=   Double.valueOf("89");
        double z = z1.doubleValue();
        System.out.println(z);
    }
}
