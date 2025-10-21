package testngdemoo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	@DataProvider
	public Object dataset()
	{
		Object obj[][]= new Object[3][2];
		obj [0][0]="abhi@gmail.com";
		obj [0][1]="123123123";
		obj [1][0]="test@gmail.com";
		obj [1][1]= "12345678";
		obj [2][0]="qa@gmail.com";
		obj [2][1]="25252526";
		return obj;
	}
	@Test(dataProvider ="dataset")
	public void facebook(String uname , String pword) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("email")).sendKeys(uname);
		driver.findElement(By.id("pass")).sendKeys(pword);
		Thread.sleep(2000);
		driver.close();
		
		
	}

}
