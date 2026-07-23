package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {
	
	Properties pro;
	
	public ReadConfig() throws IOException  {
		
		pro = new Properties();
		
		FileInputStream fis = new FileInputStream(
				"src/test/resources/config.properties");
		
		pro.load(fis);
		
	}
	
	public String geturl() {
		return pro.getProperty("url");
		
	}
	
	public String getUsername() {
		return pro.getProperty("username");
		
	}
	
	public String getPassword() {
		return pro.getProperty("password");
		
	}

}
