package Filehandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class propertiesDemo {

	public static void main(String[] args) throws IOException {

		FileInputStream fis=new FileInputStream("properties\\config.properties");
		Properties wr=new Properties();
		wr.load(fis);
		
		//for read
		System.out.println(wr.getProperty("browser"));
		
		//for write
		wr.setProperty("101", "Sri");
		
		FileOutputStream fos=new FileOutputStream("properties\\\\config.properties");
		wr.store(fos, null);
	}

}
