package maven;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Capability {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
ChromeDriver driver=new ChromeDriver();
Capabilities capabilities=((RemoteWebDriver)driver).getCapabilities();
System.out.println(capabilities.getBrowserName());
System.out.println(capabilities.getBrowserVersion());

System.getProperties().list(System.out);
System.out.println("java version "+System.getProperty("java.version"));
System.out.println("os version "+System.getProperty("os.version"));

		
	}

}
