package abstact;
abstract class demo2 {
    int x,y;
    void f1(){
        x=6;
        y=9;
    }
    abstract void f2();
   demo2(){
        System.out.println("parents constructor");

    }
}
class demo1 extends demo2{
    void f3(){

    }
     demo1(){
        System.out.println("child constructor");
    }
    void f2(){
        System.out.println(x);
        System.out.println(y);
    }
}
class demo  {
    public static void main(String[] args) {
        demo1 d1 = new demo1();
//        d1.f1();
//        d1.f2();


    }


//
//


        }


