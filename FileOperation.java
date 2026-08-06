import java.io.*;
import java.util.*;
class FileOperation
{
     public static void main(String args[])
     {
      System.out.println("file operation");
      System.out.println("1.create file");
      // System.out.println("2.Get the information");
      System.out.println("2.write to a file");
      System.out.println("3.Read form a file ");
      System.out.println("4.delete a file");
      Scanner sc=new Scanner(System.in);
      int num=sc.nextInt();
      File fcreate=new File("D:.txt");
     switch(num)
     {
        case 1:
        try{
            if(fcreate.createNewFile())
            {
               System.out.println("create file successfully");
            }
            else
            {
              System.out.println("some proble of file createfile");
            }
          }
          catch(IOException e)
          {
              System.out.println("file doesnt create...");
          }
          break;
        // case 2:
        //    if(fcreate.exists())
        //    {
        //     System.out.println(fcreate.getName());
        //     System.out.println(fcreate.getAbsolutePath());
        //     System.out.println(fcreate.canRead());
        //     System.out.println(fcreate.canWrite());
        //    }
        //    else
        //    {
        //     System.out.println("firstly create a file");
        //    }
        //    break;
        case 2:
          try{
            FileWriter fwrite=new FileWriter("D:filewrite.txt");
            fwrite.write("java is object oriented programming language..");
            fwrite.close();
            System.out.println("file is content is successfully writed");
          }
          catch(IOException e)
          {
            System.out.println("file is not created");
          }
          break;
          case 3:
          try {  
            File f1 = new File("D:FileOperationExample.txt");    
            Scanner sc1= new Scanner(f1);  
            while (sc1.hasNextLine()) {  
                String fileData = dataReader.nextLine();  
                System.out.println(fileData);  
            }  
            dataReader.close();  
        }
         catch (FileNotFoundException e) {  
            System.out.println("Unexcpected error occurred!");  
            e.printStackTrace();  
        } 
        break;
          case 4:
         
          File fdelete=new File("D:filewrite.txt");
          if(fdelete.delete())
          {
            System.out.println("file is successfully deleted");
          }
          else
          {
            System.out.println("file is not deleted");
          }
          break;
          default:
           System.out.println("you not selected in any file operation");
       }  
       sc.close();
     }
}