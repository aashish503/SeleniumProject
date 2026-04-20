package Demo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

import junit.framework.Assert;

import org.testng.annotations.*;

public class OrangeHrm {
	
	public String baseUrl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	public WebDriver driver;
	
	@BeforeTest
	public void setup() {
		
		System.out.println("Before Test Executed ");
		
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(baseUrl);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
	}
	@Test (priority =2)
	public void LoginTestWithValidCreditional() {
		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		String pageTitle = driver.getTitle();
		
//		if (pageTitle.equals("OrangeHRM")) {
//			System.out.println("Login Successfully");
//		}else {
//			System.out.println("Login Failed");
//		}
		LogOut();
		Assert.assertEquals("OrangeHRM", pageTitle);
	}
	@Test (priority =1)
	public void LoginInvalidCreditional() throws InterruptedException {
	driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("Tears");
		
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		String mesage_expected ="Invalid credentials";
		String message_actual= driver.findElement(By.xpath("//p[@class=\"oxd-text oxd-text--p oxd-alert-content-text\"]")).getText();
		Assert.assertTrue(message_actual.contains(mesage_expected));
		Thread.sleep(1500);
	}
	@Test (priority =3)
	public void addEmployee() throws InterruptedException {
		Login();
		driver.findElement(By.xpath("//span[text()=\"PIM\"]")).click();
		driver.findElement(By.xpath("//a[text()=\"Add Employee\"]")).click();
		driver.findElement(By.xpath("//input[@name=\"firstName\"]")).sendKeys("Ashish");
		driver.findElement(By.xpath("//input[@name=\"middleName\"]")).sendKeys("Vilas");
		driver.findElement(By.xpath("//input[@name=\"lastName\"]")).sendKeys("Jawal");		
		driver.findElement(By.xpath("//button[text()=\" Save \"]")).click();
		Thread.sleep(5000);
		LogOut();
		
	}
	@Test (priority =4)
	public void searchEmployee() throws InterruptedException {
		Login();
		driver.findElement(By.xpath("//span[text()=\"PIM\"]")).click();
		driver.findElement(By.xpath("//a[text()='Employee List']")).click();
		driver.findElement(By.xpath("(//input)[2]")).sendKeys("Ashish");
		driver.findElement(By.xpath("//button[text()=\" Search \"]")).click();
		driver.findElement(By.xpath("(//div[@role=\"row\"])[2]")).click();
		
LogOut();
		
	}
	@Test (priority =7)
	public void UploadConfigure() throws InterruptedException, AWTException {
		Login();
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		driver.findElement(By.xpath("//span[text()=\"Configuration \"]")).click();
		driver.findElement(By.xpath("//a[text()=\"Data Import\"]")).click();
		driver.findElement(By.xpath("//div[text()=\"Browse\"]")).click();
		Robot rb = new Robot();
		rb.delay(2000);
//		file copy keybord
		StringSelection ss = new StringSelection("Downloads\\customers.csv");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
//		paste file keybord
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);

		rb.keyRelease(KeyEvent.VK_CONTROL);
		rb.keyRelease(KeyEvent.VK_V);
		
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);

		
		driver.findElement(By.xpath("//button[text()=\" Upload \"]")).click();
		Thread.sleep(3000);
		LogOut();
	}
	@Test (priority =6)
	public void DeleteRecord() throws InterruptedException {
		Login();
		driver.findElement(By.xpath("//span[text()=\"PIM\"]")).click();
		driver.findElement(By.xpath("//a[text()='Employee List']")).click();
		driver.findElement(By.xpath("(//input)[2]")).sendKeys("Ashish");
		driver.findElement(By.xpath("//button[text()=\" Search \"]")).click();
//		driver.findElement(By.xpath("(//div[@role=\"row\"])[2]")).click();
		driver.findElement(By.xpath("//i[@class=\"oxd-icon bi-trash\"]")).click();
		driver.findElement(By.xpath("//button[text()=\" Yes, Delete \"]")).click();
		Thread.sleep(3000);
		LogOut();
	}
	@Test (priority =5)
	public void Update() throws InterruptedException {
		Login();
		driver.findElement(By.xpath("//span[text()=\"PIM\"]")).click();
		driver.findElement(By.xpath("//a[text()='Employee List']")).click();
		driver.findElement(By.xpath("(//input)[2]")).sendKeys("Ashish");
		driver.findElement(By.xpath("//button[text()=\" Search \"]")).click();
//		driver.findElement(By.xpath("(//div[@role=\"row\"])[2]")).click();
		driver.findElement(By.xpath("//i[@class=\"oxd-icon bi-pencil-fill\"]")).click();
		driver.findElement(By.xpath("//input[@name=\"firstName\"]")).sendKeys("Varsha");
		driver.findElement(By.xpath("//input[@name=\"middleName\"]")).sendKeys("Animal");
		driver.findElement(By.xpath("//input[@name=\"lastName\"]")).sendKeys("gutka");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(3000);
		LogOut();
		
	}
	
	
	public void Login() {
driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	}
	
	public void LogOut() {
		driver.findElement(By.xpath("//p[@class=\"oxd-userdropdown-name\"]")).click();
		driver.findElement(By.xpath("//a[normalize-space()=\"Logout\"]")).click();
		
		
	}
	@AfterTest
	public void TearDown() throws InterruptedException {
//		LogOut();
		
		Thread.sleep(5000);
		driver.close();
		driver.quit();
	}

}
