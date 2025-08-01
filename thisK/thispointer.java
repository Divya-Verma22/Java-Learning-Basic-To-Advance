package thisK;
class example {
    int x, y;

    public void f1(int x, int y) {
        this.x=x;
        this.y=y;


    }

    void display() {
        System.out.println(x);
        System.out.println(y);
    }
}
class example1 extends example{
    int x,y;
    void f3(int x, int y){
//        System.out.println(x);
//        System.out.println(y);
        super.x=x;
        super.y = y;

    }
    void f4(){
        System.out.println(super.x);
        System.out.println(super.y);
    }

}

public class thispointer {
    public static void main(String[] args) {
        example e1 = new example();
        e1.f1(89,89);
        e1.display();
     example1 e2= new example1();
     e2.f3(2,7);
     e2.f4();

    }
}
