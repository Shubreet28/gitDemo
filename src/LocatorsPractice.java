import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LocatorsPractice {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sidhu\\eclipse-workspaceSelenium2/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("Hello@145");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(2000);
		Assert.assertEquals(driver.findElement(By.xpath("//p[contains(text(), 'Incorrect username')]")).getText(),
				"* Incorrect username or password");
		driver.findElement(By.cssSelector(".forgot-pwd-container a")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("reset-pwd-btn")).click();
		LocatorsPractice obj = new LocatorsPractice();
		String pwd = obj.getPwd(driver);
		driver.findElement(By.xpath("//button[text()='Go to Login']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//form[@class='form']/input[1]")).sendKeys("Rahul");
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(2000);
		Assert.assertEquals(driver.getCurrentUrl(), "https://rahulshettyacademy.com/locatorspractice/");
		driver.close();
		driver.navigate();
	}

	public String getPwd(WebDriver driver) {
		String tempPwdMsg = driver.findElement(By.className("infoMsg")).getText();
		String pwdFinal = tempPwdMsg.split("'")[1].split("'")[0];
		System.out.println(pwdFinal);
		return pwdFinal;
	}

}
