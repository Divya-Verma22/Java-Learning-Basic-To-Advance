package constructor;
class demo {
//    int x,y,s;
    demo(int p, int q, int z){
        System.out.println(p);
        System.out.println(q);
        System.out.println(z);

    }
    demo(int f, int j){
        System.out.println(f);
        System.out.println(j);
    }
    demo(int w){
        System.out.println(w);
    }
    demo(){
        System.out.println("this construtor is called");
    }
    //when there is more than one constructor !! thisis calledconstructor overloading

}
class construct{
    public static void main(String[] args) {
//        demo d1 = new demo(2,3,4);
//        demo d4 = new demo(5,7);
//        demo  d2 = new demo(7);
        demo d3 = new demo();




    }
}
