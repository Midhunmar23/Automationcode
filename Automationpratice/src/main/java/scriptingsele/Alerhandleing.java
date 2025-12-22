package scriptingsele;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.Base;

public class Alerhandleing extends Base
{
	
	public void simpleAlert()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement smptalt= driver.findElement(By.xpath("//button[@onclick='jsAlert()']"));
		smptalt.click();
		
		Alert alrt= driver.switchTo().alert();
		System.out.println(alrt.getText());
		alrt.accept();
	}
	
	
	public void confirmationAlert()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement cnfalert= driver.findElement(By.xpath("//button[@onclick='jsConfirm()']"));
		cnfalert.click();
		
		Alert altr= driver.switchTo().alert();
		altr.dismiss();
	}
	
	public void prmtAlert()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement prmtalrt= driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
		prmtalrt.click();
		
		Alert alrtprt= driver.switchTo().alert();
		alrtprt.sendKeys("One");
		alrtprt.accept();
	
	}
	
	
	

	public static void main(String[] args) 
	{
		Alerhandleing alrthdle= new Alerhandleing();
		alrthdle.invokeBrowser();
		//alrthdle.simpleAlert();
		//alrthdle.confirmationAlert();
		//alrthdle.prmtAlert();

	}

}
