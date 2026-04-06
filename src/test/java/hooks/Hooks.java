package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {
//Browser Launch
	public static WebDriver driver;
	@Before
	public void setup() throws InterruptedException {
	    System.out.println("Hooks executed");
	    WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    Thread.sleep(2000);
	}
	@After
	public void tearDown(Scenario scenario) {

	    if (scenario.isFailed()) {
	        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	        scenario.attach(screenshot, "image/png", "Failure Screenshot");
	    }

	    driver.quit();
	}
}
