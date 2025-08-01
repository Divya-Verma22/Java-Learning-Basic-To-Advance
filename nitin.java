class area{
    int x;
private     int y;
     void fun1(){
        System.out.println("area 1");
    }
     void fun2(){
        System.out.println("area 2");
    }
}



 class nitin {
    static void fun1()
    {
        System.out.println("a");
    }
   static void fun2()
    {
        System.out.println("b");
    }
    public static void main(String[] args) {
       area a1 = new area();
       area a2 = new area();
       a2.x=51;
       a1.x=8;

        System.out.println(a1.x);
//        System.out.println(a1.y);

        System.out.println(a2.x);
//        System.out.println(a2.y);
    }
}
