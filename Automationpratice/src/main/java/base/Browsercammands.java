package base;

public class Browsercammands  extends Base
{
	
	public void browserCmds()
	{
		driver.getTitle();
		String title= driver.getTitle();
		System.out.println(title);
		
		driver.getCurrentUrl();
		String currenturl= driver.getCurrentUrl();
		System.out.println(currenturl);
		
		driver.getPageSource();
		String srcpage= driver.getPageSource();
		System.out.println(srcpage);
		
	}
	
	

	public static void main(String[] args)
	{
		
		Browsercammands browsercammands= new Browsercammands();
		browsercammands.invokeBrowser();
		browsercammands.browserCmds();
		browsercammands.closeBrowser();
	

	}

}
