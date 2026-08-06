import java.util.Scanner;   
   
class ReadFile {  
    public static void main(String[] args) {  
        try {  
            // Create f1 object of the file to read data  
            File f1 = new File("D:FileOperationExample.txt");    
            Scanner sc = new Scanner(f1);  
            while (sc.hasNextLine()) {  
                String fileData = dataReader.nextLine();  
                System.out.println(fileData);  
            }  
            dataReader.close();  
        }
         catch (FileNotFoundException exception) {  
            System.out.println("Unexcpected error occurred!");  
            exception.printStackTrace();  
        }  
    }  
}  
