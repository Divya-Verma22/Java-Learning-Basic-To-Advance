package cursor;

import java.util.Enumeration;
import java.util.Vector;

public class Emeration {
    public static void main(String[] args) {
        Vector v1 = new Vector();
        v1.add("A");
        v1.add("B");
        v1.add("r");
        v1.add("D");
        Enumeration k1 = v1.elements();
       while(k1.hasMoreElements()) {
           System.out.println(k1.nextElement());
       }
    }
}
