import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class ReadData {
    public void read(){
        Scanner in;
        try{
            
            int count=1;
            in = new Scanner(new File("songs 2025-2026 ANSI.csv"));
            while(in.hasNext()){
                String line = in.nextLine();
                System.out.println(count+ ": "+ line.split(",")[0]);
                
                count++;
                
                
            }
            in.close();
        }
        catch(IOException e){
            System.out.println("Error in file reading");
        }
        
    }
}
