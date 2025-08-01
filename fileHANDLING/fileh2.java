package fileHANDLING;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class fileh2 {
    public static void main(String[] args) throws IOException
    {
String s1 = "  chutiya rozy nahi toh ";
        FileOutputStream f1 = new FileOutputStream("a.txt", true);
        char c1[] = s1.toCharArray();
        for(int i=0; i< c1.length;i++){
            f1.write(c1[i]);
        }

        f1.close();
    }
}
