package automationproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FastWebsiteAutomation {

	@Test
	
	public void fastwebsite() throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://fast.com/");
	        WebElement runningspeed=driver.findElement(By.xpath("//div[@id='speed-value']"));
	        while (driver.findElements(By.cssSelector(".speed-results-container.succeeded")).isEmpty()) {
	            System.out.println("Current speed: " + runningspeed.getText());
	            Thread.sleep(500); // To avoid hammering CPU
	        }

	        // Final speed
	        System.out.println("Final speed is: " + runningspeed.getText());
	        driver.quit();
	    }
}
