package demo;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Practice {
	@Test
	
	public void redData() throws IOException{
		FileInputStream fis=new FileInputStream("./src/test/resources/OrangeHrm_commonData/CommonData.properties");
		Properties prop=new Properties();
		prop.load(fis);
		
		String URL=prop.getProperty("url");
		//System.out.println(URL);
		String Browser=prop.getProperty("browser");
		String ValidUserName=prop.getProperty("username");
		String ValidPassword=prop.getProperty("password");
		
		System.out.println("the default browser for testing is"+Browser);
		System.out.println("the url of the application for testing is:"+URL);
		System.out.println("the valid user name for the application is:"+ValidUserName);
		System.out.println("the valid password for the application is:"+ValidPassword);
		
	}

}
