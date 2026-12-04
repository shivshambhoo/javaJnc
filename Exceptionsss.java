import java.io.FileNotFoundException;
import java.io.FileReader;

public class Exceptionsss {
    public static void main(String[] args)  {
    //    try{
    //      FileReader file = new FileReader("data.txt");
    //      System.out.println("File opened successfully");
    //    }catch(Exception e){
    //      System.out.println(e.getMessage());
    //    }  
     
    try{
        readFile2();
    }catch(Exception e){
        System.out.println(e.getMessage());
    }

    }

    static void readFile2() throws Exception{
        readFile();
    }

     static void readFile() throws Exception  {
         FileReader file = new FileReader("data.txt");
     } 


}
