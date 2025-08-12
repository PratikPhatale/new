package utility;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	public static Properties initProperties() {
		Properties prop = new Properties();
	
	try {
		FileInputStream fis= new FileInputStream("src/test/resources/resource/data.properties");
	}catch(Exception e) {
		e.printStackTrace();
		}
	return prop;
	}

}
