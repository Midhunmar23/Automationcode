package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base 
{
	
	public WebDriver driver;
	
	public void invokeBrowser()
	{
		driver= new ChromeDriver();
		driver.get("https://selenium.qabible.in/");
		driver.manage().window().maximize();
		
	}
	
	public void closeBrowser()
	{
		//driver.close();
	}
	
	public static void main(String[] args) 
	{
		Base InvokeBrowser= new Base();
		InvokeBrowser.invokeBrowser();
		InvokeBrowser.closeBrowser();
		
		
	}

}
