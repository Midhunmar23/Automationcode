package scriptingsele;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import base.Base;

public class Actionclss extends Base
{
	
	public void dropDown()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		Actions actn= new Actions(driver);
		WebElement sorc= driver.findElement(By.xpath("//span[text()='Draggable n°2']"));
	    WebElement trgt=driver.findElement(By.xpath("//div[@id='mydropzone']"));
	    actn.dragAndDrop(sorc, trgt).perform();
	    
	}
	
	public void mouseHover()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement mhover= driver.findElement(By.xpath("//span[text()='Draggable n°3']"));
		Actions mhract= new Actions(driver);
		mhract.moveToElement(mhover);
		
	}
	
	public void rigtClic()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement ritclick= driver.findElement(By.xpath("//a[@href='dynamic-load.php']"));
		Actions rtclc= new Actions(driver);
		rtclc.contextClick(ritclick).perform();
	}
	
	public void dobleClck()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dblclc= driver.findElement(By.xpath("//span[text()='Draggable n°3']"));
		Actions actr= new Actions(driver);
		actr.doubleClick( dblclc).perform();
	}
	
	
	

	public static void main(String[] args) 
	{
		Actionclss actionclss= new Actionclss();
		actionclss.invokeBrowser();
		//actionclss.dropDown();
		//actionclss.mouseHover();
		//actionclss.rigtClic();
		actionclss.dobleClck();

	}

}
