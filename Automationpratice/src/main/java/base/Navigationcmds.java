package base;

public class Navigationcmds  extends Base
{
	
	public void naviCmd()
	{
		driver.navigate().to("https://www.flipkart.com/");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
	}

	public static void main(String[] args) 
	{
		Navigationcmds navCmds=new  Navigationcmds();
		navCmds.invokeBrowser();
		navCmds.naviCmd();
		
		
		
	}

}
