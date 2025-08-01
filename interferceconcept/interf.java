package interferceconcept;
interface i1 {
    int x = 6;

    void f1();

    static void f2() {
        System.out.println("i love java");

    }
}
    interface i2 extends i1{
        int y=2;
        void f3();

    }
class c1 implements i2{
    public void f1(){

    }
    public void f3(){

    }
}





public class interf {
    public static void main(String[] args) {
        i1.f2(); //static function can have in interferce
c1 c1 = new c1();
        System.out.println(c1.x);
        System.out.println(c1.y);
    }
}
