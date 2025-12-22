package scriptingsele;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import base.Base;

public class Dropbdwonhandleing  extends Base
{
	
	public void dropDwnHnd()
	{
		WebElement drpdhnd= driver.findElement(By.xpath("//a[@href='simple-form-demo.php']"));
		 drpdhnd.click();
		 WebElement selecinpbuttn= driver.findElement(By.xpath("//a[@href='select-input.php']"));
		 selecinpbuttn.click();
		 WebElement drpbuttn= driver.findElement(By.xpath("//select[@id='single-input-field']"));
		 Select dprd=new Select(drpbuttn);
		 //dprd.selectByValue("Yellow");
		// dprd.selectByVisibleText("Green");
		 dprd.selectByIndex(1);
		 
		 
	}
	
	

	public static void main(String[] args) 
	{
		
		Dropbdwonhandleing  drpdhndle=new Dropbdwonhandleing ();
		drpdhndle.invokeBrowser();
		drpdhndle.dropDwnHnd();
		

	}

}
