package scriptingsele;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.Base;

public class Tableselinum  extends Base
{
	
	public void tblestc()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement tbldata= driver.findElement(By.xpath("//div[@id='dtBasicExample_wrapper']"));
		System.out.println(tbldata.getText());
	}
	
	public void tbClom()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement tdclm= driver.findElement(By.xpath("//div[@id='dtBasicExample_wrapper']//tbody//tr[6]"));
		System.out.println(tdclm.getText());
		
	}
	
	public void tbRow()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement trrow= driver.findElement(By.xpath("//table[@id='dtBasicExample']//tbody//tr[4]//td[3]"));
		System.out.println(trrow.getText());
	}
	
	public void tbrofeth()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		List<WebElement> trelmt= driver.findElements(By.xpath("//table[@id='dtBasicExample']//tr[5]//td[2]"));
		for(WebElement pto:trelmt)
		{
			if (pto.getText().contains("Accountant"))
          {
        	  
				System.out.println(pto.getText());
				break;
	
            }
			
			else
			{
				System.out.println("Not aviable");
			}
		}
		
		
	}
	

	public static void main(String[] args) 
	{
		 
		Tableselinum  tble=new  Tableselinum();
		tble.invokeBrowser();
		//tble.tblestc();
		//tble.tbClom();
		//tble.tbRow();
		tble.tbrofeth();

	}

}
