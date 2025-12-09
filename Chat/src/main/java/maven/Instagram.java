package maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Instagram {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
ChromeDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.instagram.com/");
Thread.sleep(5000);

WebElement username=driver.findElement(By.name("username"));
username.sendKeys("sekarrajappa15");
Thread.sleep(2000);

WebElement password=driver.findElement(By.name("password"));
password.sendKeys("@a1b2c3d4");
Thread.sleep(2000);

WebElement button=driver.findElement(By.xpath("//button[@type'submit']"));
button.click();
	}

}
