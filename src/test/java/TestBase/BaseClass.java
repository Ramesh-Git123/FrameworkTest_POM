package TestBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;  //common driver
	public static Properties prop;          //common property call
	
	//@BeforeClass  //without parallel testing
	public void tearUp()
	{
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
	}
	
	@BeforeClass(groups= {"Sanity","Regression","Master"})
	@Parameters({"Browser"}) //same name as "Browser" in xml file
	public void tearUp(String br) throws IOException
	{
		switch(br)
		{
		case "chrome" : driver=new ChromeDriver();
		break;
		case "firefox" : driver=new FirefoxDriver();
		break;
		case "edge" : driver=new EdgeDriver();
		break;
		default : System.out.println("Invalid browser");
		return;
		}
		//property file
		FileReader file=new FileReader(".//src/test/resources/Config.properties"); //OR
		//FileReader file=new FileReader(System.getProperty("user.dir") + "\\Config.properties");  
		prop=new Properties();
		prop.load(file);
		

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(prop.getProperty("ApplicationURL")); //call from property file
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master"})
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.close();
	}
	
	//Common method
	//1.Random method
	public String randomString()
	{
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	public String randomNumber()
	{
		String generatedNumber=RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}
	public String randomAlphanumeric()
	{
		String generatedNumber=RandomStringUtils.randomNumeric(10);
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return (generatedNumber + generatedString);
	}
	
	//2.Screendhot
	//1.full screenshot
	public void fullScreenshot()
	{
		TakesScreenshot ts= (TakesScreenshot) driver;
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir")+"\\Screenshot\\fullpage.png");//project>folder(Screenshot)>file(fullpage.png) --path
		sourcefile.renameTo(targetfile);
		
	}
	
	//2.Specific screenshot
	public void specificScreenshot()
	{
		WebElement specifiarea=driver.findElement(By.xpath("//div[@class='list-group']")); //specifc location xpath--Menu section
		File sourcefile=specifiarea.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir")+"\\Screenshot\\specificpage.png");
		sourcefile.renameTo(targetfile);
	}
}
