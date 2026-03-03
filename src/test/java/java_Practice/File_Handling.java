package java_Practice;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class File_Handling {

	public static void main(String[] args) throws IOException {
		
		File f = new File("src/test/resources/file.txt");
        System.out.println("File Created!");
        
        FileWriter w = new FileWriter(f);
        w.write("Hello Everyone!!\nWelcome to CodeDisha!!");
        w.close();
        
        FileReader r=new FileReader(f);
        int ch;
        while ((ch = r.read())!=-1){
        	System.out.print((char) ch);
        	
        }
        r.close();
        System.out.println(f.length());
        System.out.println(f.canRead());
        System.out.println(f.canWrite());
        System.out.println(f.getAbsolutePath());
        System.out.println(f.getPath());
        System.out.println(f.getName());
        System.out.println(f.exists());      
	}

}
