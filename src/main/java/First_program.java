import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;


public class First_program {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
		
		String name="Tamil";
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.xpath("//a[text()='Forgot your password?']")).click();
		driver.findElement(By.cssSelector("input[type='text']:nth-child(2)")).sendKeys(name);
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("email@gmail.com");
		driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("9876543210");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Reset Login']")));
		driver.findElement(By.xpath("//button[text()='Reset Login']")).click();
		String str=driver.findElement(By.cssSelector(".infoMsg")).getText();
		String password=str.split("'")[1].split("'")[0];
		System.out.println(password);
		Thread.sleep(1000);
		driver.findElement(By.className("go-to-login-btn")).click();
		driver.findElement(By.id("inputUsername")).clear();
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("chkboxOne")));
		driver.findElement(By.name("chkboxOne")).click();
		driver.findElement(By.name("chkboxTwo")).click();
		driver.findElement(By.cssSelector(".submit.signInBtn")).click();
		
		String greet = driver.findElement(By.xpath("//h2[text()='Hello ']")).getText();
		System.out.println(greet);
		
		String gname =greet.split(" ")[1];
		
//		SoftAssert softAssert = new SoftAssert();
//		softAssert.assertEquals(name, gname);
//		
//		softAssert.assertAll();
		
	    String result = gname.replace(","," ").trim();
		System.out.println(result);
		
		Assert.assertEquals(name , result);
		
		driver.quit();
		
	}

}
