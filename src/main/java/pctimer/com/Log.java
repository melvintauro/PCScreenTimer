package pctimer.com;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class  Log {
	private static  String calledFrom;
	static String location = System.getProperty("user.dir");
	static Path path1 = Paths.get(location+"/logs.txt");
	
	static List<String> lines = new ArrayList<>();
	

	
			public static void M(String M) {
				String callerClassName= null ;
				Log.calledFrom=M;
				StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
				if (stackTrace.length > 2) {
			             callerClassName = stackTrace[2].getClassName();
			    }
				
			
				String content = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss"))+"-- Message:-" +Log.calledFrom  +"--Called From :- " + callerClassName ;
				try {
					
					lines.add(content);
					
 					Files.write(path1,lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, 
 						    StandardOpenOption.APPEND);
 				
 					
				} catch (IOException e) {
 					// TODO Auto-generated catch block
 					e.printStackTrace();
 				}
				
				
			}
	
			
			public static void readFile (){
		        String filePath = "example.txt";

		        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
		            String line;
		            while ((line = reader.readLine()) != null) {
		                System.out.println(line);
		            }
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }	
			
	
	
}