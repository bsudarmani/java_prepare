package mypack;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Properties;

import javax.swing.text.Style;
public class PropertiesDemo {
    public static void main(String args[])throws IOException
    {
        Properties pp=new Properties();
        FileInputStream fis=new FileInputStream("D:\\java program\\collection\\mypack\\test.properties");
        pp.load(fis);
        System.out.println(pp);
        String str=pp.getProperty("dosai");
        System.out.println(str);
        pp.setProperty("dosai","35");
        FileOutputStream fos=new FileOutputStream("D:\\java program\\collection\\mypack\\test.properties");
        pp.store(fos,"change the dosai amount");
        System.out.println(pp);
    }
}
