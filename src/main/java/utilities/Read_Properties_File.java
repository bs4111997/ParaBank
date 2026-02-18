package utilities;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Read_Properties_File {

	public static Properties read_Properties() throws IOException {
		String file_path = System.getProperty("user.dir")+"/src/main/java/configuration/config.properties";

		FileInputStream file = new FileInputStream(file_path);
		Properties props = new Properties();
		props.load(file);
		return props;
	}
}