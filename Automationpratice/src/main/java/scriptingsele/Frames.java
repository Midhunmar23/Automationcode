package scriptingsele;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.Base;

public class Frames extends Base
{
	
	public void frms()
	{
		driver.navigate().to("https://demo.guru99.com/test/guru99home/");
		WebElement frms= driver.findElement(By.xpath("//iframe[@id='a077aa5e']"));
		driver.switchTo().frame(frms);
		WebElement ifrmf= driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
		ifrmf.click();
		
		
	}
	

	public static void main(String[] args) 
	{
		
		Frames ifrm= new Frames();
		ifrm.invokeBrowser();
		ifrm.frms();
	
	}

}
