package maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Orange {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
ChromeDriver driver=new ChromeDriver();
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
driver.manage().window().maximize();
Thread.sleep(2000);

WebElement username=driver.findElement(By.name("username"));
username.sendKeys("Admin");
Thread.sleep(2000);

WebElement password=driver.findElement(By.name("password"));
password.sendKeys("admin123");
Thread.sleep(2000);

WebElement button=driver.findElement(By.xpath("//button[@type='submit']"));
button.click();
	}

}
