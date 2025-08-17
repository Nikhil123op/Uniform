package uniform12;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class night {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
		driver.get("https://www.facebook.com/");
		WebElement password = driver.findElement(By.name("login"));
	//	password.sendKeys("adimn");
		password.submit();
		String colour = password.getCssValue("colour");
		System.out.println("colour:" );

	}

}
