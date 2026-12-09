package BaseLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BasicUtility.PropertyReader;
import BasicUtility.Utils;

public class BASEClass  implements PropertyReader, Utils {
	String path = "C:\\Users\\harsh\\eclipse-workspace\\AutomationFrameWork06July\\src\\main\\resources\\Config\\Configuration.properties";
	protected WebDriver driver;
	public void setup(String browser,String env) throws IOException {
		String url="";
		if (browser.equalsIgnoreCase("Chrome")) {
			 driver = new ChromeDriver();
		}else if (browser.equalsIgnoreCase("edge")) {
			 driver = new EdgeDriver();
		}
		if(env.equalsIgnoreCase("qa")) {
			 url = readData(path,"QAURL");
			}else if (env.equalsIgnoreCase("UAT")) {
			url=readData(path,"UATURL");
		   
	}
	 driver.get(url);
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	

	@Override
	public String readData(String path, String key) throws IOException  {
	    FileInputStream fis = new FileInputStream(path);
	    Properties p = new Properties();
	    p.load(fis);
	    return p.getProperty(key);
	}
      public void tearDown() {
    	  driver.quit();
      }


	  @Override
	  public void clickOnEle( WebDriver driver ,WebElement ele) {
		// TODO Auto-generated method stub
		  try {
		  WebDriverWait Wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		  Wait.until(ExpectedConditions.elementToBeClickable(ele)).click(); }
		catch(Exception e) {
			Actions a = new Actions(driver);
			a.click(ele);
		}
	
	  }
}
