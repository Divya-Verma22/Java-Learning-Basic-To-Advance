class pagal{
    int x;
    private static int y;
    static void fun1()
    {
        y = 10;
    }
    static void fun2()
    {
        System.out.println(y);
    }


}


class instanceconcept {
    public static void main(String[] args) {
//       pagal p1 = new pagal();

        pagal.fun1();
        pagal.fun2();



    }
}
