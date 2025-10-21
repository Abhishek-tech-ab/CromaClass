package testngdemoo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngCodeMaven {


	

		WebDriver driver;
		@BeforeTest
		public void browseropen()
		{
			driver = new ChromeDriver();
			driver.get("https://www.facebook.com");
			driver.manage().window().maximize();
		}
		@Test
		public void Testcase1()
		{
			driver.findElement(By.id("email")).sendKeys("abhishek@gmail.com");
			driver.findElement(By.id("pass")).sendKeys("12345678");
			driver.navigate().refresh();
		}
		@Test
		public void Testcase2()
		{
			driver.findElement(By.id("email")).sendKeys("abhi@gmail.com");
			driver.findElement(By.id("pass")).sendKeys("12348");
			driver.navigate().refresh();
		}
		@Test
		public void Testcase3()
		{
			driver.findElement(By.id("email")).sendKeys("abhisheeeeeek@gmail.com");
			driver.findElement(By.id("pass")).sendKeys("123565656565645678");
			driver.navigate().refresh();
		}
		@Test
		public void Testcase4()
		{
			driver.findElement(By.id("email")).sendKeys("abhiiuytrttshek@gmail.com");
			driver.findElement(By.id("pass")).sendKeys("123");
			driver.navigate().refresh();
		}
		@Test
		public void Testcase5()
		{
			driver.findElement(By.id("email")).sendKeys("abhisheuygvffk@gmail.com");
			driver.findElement(By.id("pass")).sendKeys("12345678");
			driver.navigate().refresh();
		}
		
		@AfterTest
		public void browserclose()
		{
			driver.close();
		}

	}

