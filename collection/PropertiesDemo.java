import java.util.Properties;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
public class PropertiesDemo {
    public static void  main(String args[])throws IOException
    {
        Properties pp=new Properties();
        FileInputStream fis=new FileInputStream("D:\\java program\\collection\\text.properties");
        pp.load(fis);
        System.out.println(pp);
       String str=pp.getProperty("java");
       System.out.println(str);
       pp.setProperty("python", "springboot");
       FileOutputStream fos=new FileOutputStream("D:\\java program\\collection\\text.properties");
       pp.store(fos,"java change the core subject");
       System.out.println(pp);
    }
}
