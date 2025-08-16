package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import config.BaseClass;



public class DocumentPage extends BaseClass {
	
	@Parameters("servers")
	@Test(timeOut=200000)
	public void findServer(String servers) {
		getServer(servers);
	}
	
	@Test(dataProvider = "timerCreds")
	public void log_Doc(String email, String pword) throws InterruptedException {
		baseLogin(email, pword);
		Thread.sleep(500);
		driver.findElement(By.xpath("//a[@title='Documents']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'Home')]")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'View Options')]")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".x-tree-icon")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Date modified')]")));
		driver.close();
	}

}
