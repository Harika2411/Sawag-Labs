package swaglab.GenericUtilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	

	public String readDataFromPropertyFile(String key) throws IOException {
		
		FileInputStream f=new FileInputStream(".\\src\\test\\resources\\CommonData1.properties");
	    
		Properties prop=new Properties();
		prop.load(f);
		String val=prop.getProperty(key);
		return val;
		
	}
	
	

}
