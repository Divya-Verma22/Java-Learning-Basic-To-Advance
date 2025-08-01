
class a
{
    int x;
  private static   int y;
  void fun1()
  {
      y = 22;
  }
  void fun2()
  {
      System.out.println(y);
  }
  void fun3()
  {
     y=56;
  }

}





 class staticmember {
     public static void main(String[] args) {
         a a1 = new a();
         a a2 = new a();
         a1.fun1();
         a2.fun2();
         a1.fun3();
     }
}
