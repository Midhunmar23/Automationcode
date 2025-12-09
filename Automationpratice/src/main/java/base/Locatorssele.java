package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locatorssele  extends Base
{
	
	
	public void id()
	{
	    //driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement idloc=  driver.findElement(By.xpath("//*[@id=\"collapsibleNavbar\"]/ul/li[2]/a"));
		idloc.click();
		
		WebElement idtextfild= driver.findElement(By.id("single-input-field"));
		idtextfild.sendKeys("Yes");
	}
	
	

	public static void main(String[] args) 
	{
		
		Locatorssele locator= new  Locatorssele();
		locator.invokeBrowser();
		locator.id();
		
		
	}

}
