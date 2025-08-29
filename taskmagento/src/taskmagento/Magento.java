package taskmagento;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Magento {

	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","C:\\Users\\USER\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
	
		driver.get("https://magento.softwaretestingboard.com/"); 

		
		
		driver.findElement(By.xpath("/html/body/div[2]/header/div[1]/div/ul/li[3]/a")).click();
		try
		{
		driver.findElement(By.xpath("/html/body/div/div/div[1]/div[1]/div/svg/path[1]")).click();
		}
		catch(Exception e)
		{
			System.out.println("No Advertisement popup appeared");
		}
	driver.findElement(By.id("firstname")).sendKeys("Sneha");
	driver.findElement(By.id("lastname")).sendKeys("N S");
	driver.findElement(By.id("email_address")).sendKeys("snehastephanson@gmail.com");
	driver.findElement(By.id("password")).sendKeys("Sneha@123");
	driver.findElement(By.id("password-confirmation")).sendKeys("Sneha@123");
	driver.findElement(By.xpath("/html/body/div[2]/main/div[3]/div/form/div/div[1]/button/span")).click();
	}
	
}
