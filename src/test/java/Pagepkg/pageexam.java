package Pagepkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class pageexam {
WebDriver driver;

@FindBy(xpath="//a[@class='login']")
WebElement login;
@FindBy(xpath="//input[@id='ulogin']")
WebElement log;

@FindBy(xpath="//input[@id='upass']")
WebElement upass;

@FindBy(xpath="//input[@id='sub_logbtn']")
WebElement submit;

@FindBy(xpath="//a[@role='button']")
WebElement districtwise;

@FindBy(xpath="/html/body/header/div[1]/div/div/ul/li[8]/a")
WebElement district ;

@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/div/div[1]/div/div/a")
WebElement viewdetails;

@FindBy(xpath="//input[@placeholder='Name']")
WebElement name;

@FindBy(xpath="//input[@placeholder='Phone']")
WebElement phone;

@FindBy(xpath="//input[@placeholder='Email']")
WebElement email;

@FindBy(xpath="//textarea[@placeholder='Message']")
WebElement msg;

@FindBy(xpath="//input[@value='Send']")
WebElement send;

@FindBy(xpath="//img[@alt='Kerala Property']")
WebElement logo;
public pageexam(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public String gettitle()
{
	return driver.getTitle();
	
	
	}
public void login()
{
	login.click();
	log.sendKeys("aiswaryap6.80@gmail.com");
	upass.sendKeys("101010");
	submit.click();
}
public void finddistrict()
{
    Actions actions = new Actions(driver);
    actions.moveToElement(districtwise).perform();
    actions.moveToElement(district).click().perform();
	
}
public void viewdetails()
{
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("arguments[0].scrollIntoView(true);", viewdetails);
    viewdetails.click();
}
public void quickcontact()
{
	name.sendKeys("Aiswarya P");
    phone.sendKeys("9876543210");
    email.sendKeys("aiswaryp80@gmail.com");
    msg.sendKeys("Hello, I am interested in your services. Please contact me.");
    send.click();
}
public void logodisplayed()
{
    boolean logodisplay=logo.isDisplayed();
    System.out.println("Logo is displayed: " + logodisplay);
}
}