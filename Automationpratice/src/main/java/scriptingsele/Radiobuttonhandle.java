package scriptingsele;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.Base;

public class Radiobuttonhandle extends Base
{
	
	public void rdioButtonHndle()
	{
		WebElement inptfrmclc= driver.findElement(By.xpath("//a[@href='simple-form-demo.php']"));
		inptfrmclc.click();
		WebElement locradibtt= driver.findElement(By.xpath("//a[@href='radio-button-demo.php']"));
		locradibtt.click();
		WebElement clcrdbutton= driver.findElement(By.xpath("//input[@id='inlineRadio1']"));
		clcrdbutton.click();
		
		if(clcrdbutton.isSelected())
		{
			System.out.println("Selected is male");
		}
		
		
	}
	

	public static void main(String[] args) 
	{
		
		Radiobuttonhandle rdiobtt= new Radiobuttonhandle ();
		rdiobtt.invokeBrowser();
		rdiobtt.rdioButtonHndle();
		
	}

}
