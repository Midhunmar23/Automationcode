package scriptingsele;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.Base;

public class Checkboxhadle  extends Base
{
	
	public void checkBoxHandel()
	{
		WebElement chechnd= driver.findElement(By.xpath("//a[@href='simple-form-demo.php']"));
		chechnd.click();
		WebElement checkbttnclic= driver.findElement(By.xpath("//a[@href='check-box-demo.php']"));
		checkbttnclic.click();
		WebElement clccheckbox= driver.findElement(By.xpath("//input[@id='gridCheck']"));
		clccheckbox.click();
	}
	
	public void mutipleSelectCb()
	{
		
		
		
		List<WebElement> listchbx= driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		for(WebElement chkbxlist:listchbx )
		{
			if(chkbxlist.getAttribute("id").equals("check-box-two"))
			{
				chkbxlist.click();
			}
			
			
		}
		
	}
	

	public static void main(String[] args)
	{
		
		Checkboxhadle checkboxact=new Checkboxhadle();
		checkboxact.invokeBrowser();
		checkboxact.checkBoxHandel();
		checkboxact.mutipleSelectCb();
		
	}

}
