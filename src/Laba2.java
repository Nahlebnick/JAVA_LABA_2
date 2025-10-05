import java.io.*;
import java.util.*;

public class Laba2 {
    public static void main(String[] args) throws IOException
    {
        String s1 = null, s2 = null;
        File inFile = new File("input.txt");
        if (inFile.exists())
        {
	        try (BufferedReader br = new BufferedReader(new FileReader(inFile)))
	        {
	                s1 = br.readLine();
	                s2 = br.readLine();
	        }
        }

        if (s1 == null || s2 == null) {
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Введите первую строку: ");
            s1 = in.readLine();
            System.out.println("Введите вторую строку: ");
            s2 = in.readLine();
        }
       
        String result = Processor.process(s1, s2);      

        //String result = Work.work(s1, s2);

        System.out.println(result);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt")))
        {
            bw.write(result);
        }
    }
}
