package scriptingsele;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.Base;

public class Widowhadler extends Base
{
	
	public void widhadleing()
	{
		driver.navigate().to("https://webdriveruniversity.com/");
		
		WebElement ajxwdl= driver.findElement(By.xpath("//h1[text()='AJAX LOADER']"));
		ajxwdl.click();
		
		WebElement pupalt= driver.findElement(By.xpath("//h1[text()='POPUP & ALERTS']"));
		 pupalt.click();
		 
		 driver.getWindowHandle();
		 String parent=driver.getWindowHandle();
		 System.out.println(parent);
		 System.out.println("******************");
		 
		 driver.getWindowHandles();
		 Set<String> allwidos= driver.getWindowHandles();
		 for(String widitr:allwidos)
		 {
			 System.out.println(widitr);
			 driver.switchTo().window(widitr);
			 
			 System.out.println(driver.getTitle());
			 System.out.println(driver.getCurrentUrl());
			 System.out.println("************************************");
		 }
		
	}
	
	

	public static void main(String[] args) 
	{
		
		Widowhadler winhadle= new Widowhadler();
		winhadle.invokeBrowser();
		winhadle.widhadleing();

	}

}
