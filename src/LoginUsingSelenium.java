import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import org.apache.commons.io.FileUtils;

public class LoginUsingSelenium {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sidhu\\eclipse-workspaceSelenium2/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("input#password")).sendKeys("Learning@830$3mK2");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		boolean agreementSelection = driver.findElement(By.xpath("//input[@type='checkbox']")).isSelected();
		if (agreementSelection != true) {
			System.out.println("the terms and conditions were not agreed to");
		}
		driver.findElement(By.cssSelector("input[value*='Sign']")).click();
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\sidhu\\OneDrive\\Desktop\\QA\\Selenium Java-Kunal course\\Notes for interview\\screenshot.png"));
		
		
		try {
	
		WebDriverWait exWait = new WebDriverWait(driver , Duration.ofSeconds(7));
		
		exWait.until(ExpectedConditions.titleContains("Commerce"));
		exWait.until(ExpectedConditions.numberOfWindowsToBe(4));
	
		}finally {
		System.out.println(driver.getTitle());
			driver.quit();
		}
		Thread.sleep(5000);
		Assert.assertEquals(driver.getTitle(), "ProtoCommerce");
		
	
		
		
		
	}

}
