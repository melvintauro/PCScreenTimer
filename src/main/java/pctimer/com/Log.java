package pctimer.com;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class  Log {
	private static  String calledFrom;
	static String location = System.getProperty("user.dir")+"/logs.txt";
	static Path path1 = Paths.get(location);
	
	
	

	
			public static void M(String M) {
				String callerClassName= null ;
				String callerFunctName=null;
				Log.calledFrom=M;
				StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
			
				if (stackTrace.length > 2) {
			             callerClassName = stackTrace[2].getClassName();
			             callerFunctName = stackTrace[2].getMethodName() ;        
				}
				
			
				String content = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss"))+"  -- Message:-" +Log.calledFrom  +
						"     --Called From :- " + callerClassName +"   --Funct :-" + callerFunctName ;
							
				
				 // The 'true' flag enables append mode. 
		        // try-with-resources guarantees the file is closed automatically.
				try(BufferedWriter writer = new BufferedWriter(new FileWriter(location,true))) {					
					   writer.write(content);
			            writer.newLine(); // Adds a platform-specific line break
			    
 				//	Files.write(path1,lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE,StandardOpenOption.APPEND);
 				
 					
				} catch (IOException e) {
 					// TODO Auto-generated catch block
 					e.printStackTrace();
 				}
		        readFile( );	
				
			}
	
			
			public static void readFile (){
		  
		        List<String> lines = new ArrayList<>();

						        try (BufferedReader reader = new BufferedReader(new FileReader(location))) {
						            String line;
						            while ((line = reader.readLine()) != null) {
						                lines.add(line);
						              
						            }
						        } catch (IOException e) {
						            e.printStackTrace();
						        } 
								    				        
						        
						        if (lines.size()>40) {
						       
							            for (int i =0; i<20;i++) {
							            	lines.remove(i);
							            }
							  
													
																	 // try-with-resources automatically closes the writer
															        try (BufferedWriter writer = new BufferedWriter(new FileWriter(location,false ))) {
															        	 Log.M("file log created in log class ");
															            for (String item : lines) {
															                writer.write(item);
															                writer.newLine(); // Adds a line break after each item
															            }
															           Log.M("file truncated to 10 lines");
															        } catch (IOException e) {
															            e.printStackTrace();
															        }	  
																	
						 		}							
									
						    
						        
			}		         
						        
						        
		  	
	
	
}