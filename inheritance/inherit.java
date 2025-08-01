package inheritance;
class nokia1 {
  private  int x, y;

    void f1() {
        System.out.println("function1 is exceuted");
    }

    void f2() {
        System.out.println("function2 is exceuted");
    }
    nokia1(int p, int q){
       x= p;
       y =q;
        System.out.println(p);
        System.out.println(q);

        System.out.println("constructor of parents");
    }
}
    class nokia2 extends nokia1{
        int z;
        void f3(){
            System.out.println("function3 is exceuted");
        }

        nokia2(){
            super(9,7); //default by compiler
            System.out.println("constructor of child");
        }
    }



public class inherit {
    public static void main(String[] args) {
      nokia2 n1 = new nokia2();
//      n1.f1();
//      n1.f2();
//      n1.f3();


    }
}
