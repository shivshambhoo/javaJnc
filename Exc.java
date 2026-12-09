import java.io.FileReader;

public class Exc {

    public static void main(String[] args) {

       try{
         readFile2();
       }catch(Exception e){
         System.out.println(e.getMessage());
       }
    }

    static void readFile2() throws Exception{
        readFile1();
    }

    static void readFile1() throws Exception{
        readFile();
    }

    static void readFile() throws Exception{
        FileReader file = new FileReader("data.txt");
    }
    
}
