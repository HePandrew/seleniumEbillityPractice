package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pageObjects.LoginPages;

public class LawDocPage {
	
WebDriver driver;
String email = "lawbillitypro16@mailinator.com";
String pword = "Test1234";
//String server = "Server 1V";
	
	@BeforeTest
	public void url() {
		driver = new ChromeDriver();
		driver.get("https://law.ebillity.com/web/session/new");
		driver.manage().window().maximize();
	}
	
	@Parameters("servers")
	@Test
	public void lawLog(String servers) {
		
		while(!driver.getPageSource().contains(servers)) {
			driver.manage().deleteAllCookies();
			driver.navigate().refresh();
		}
		
		PageFactory.initElements(driver, LoginPages.class);
		LoginPages.userID.sendKeys(email);
		LoginPages.password.sendKeys(pword);
		LoginPages.submitButton.click();
		
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.findElement(By.xpath("//a[@title='Documents']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'Home')]")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'View Options')]")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".x-tree-icon")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Date modified')]")));
		driver.close();
	}

}
