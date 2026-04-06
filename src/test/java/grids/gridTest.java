package grids;
 
import java.net.MalformedURLException;
import java.net.URL;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
 
public class gridTest {
	WebDriver driver;
	  @Test
	public void OpenWebsite() throws MalformedURLException {
		  DesiredCapabilities capabilities = new DesiredCapabilities();
		  capabilities.setBrowserName("MicrosoftEdge");
		
		  driver= new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
		  driver.get("https://www.saucedemo.com/");
	  }
}
 