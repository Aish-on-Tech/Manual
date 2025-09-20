package Basepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import Pagepkg.pageexam;


public class baseexam {
	public  WebDriver driver;
	public pageexam pg;
  
    protected WebDriverWait wait;

    @BeforeClass
    public void setUp() {
    	 driver = new ChromeDriver();
    	    driver.manage().window().maximize();
    	    driver.get("https://keralaproperty.in/");

    	   

    	    pg = new pageexam(driver);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
