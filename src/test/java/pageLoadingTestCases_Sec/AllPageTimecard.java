package pageLoadingTestCases_Sec;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import config.BaseClass;

public class AllPageTimecard extends BaseClass{
	
	//String server = "Server 6V";

	@Test(dataProvider = "timeCardCreds")
	public void login(String email, String pword) {
		//getServer(server);
		baseLogin(email, pword);
	}
	
	@Test(priority=2, enabled = true)
	public void dashBoard() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("WidgetContainerDiv")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
		System.out.println("Dashboard page loading");
	}
	
	@Test(priority=3,enabled = true)
	public void calendar() {
		driver.findElement(By.xpath("//a[@title='Calendar']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("calendar")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='air-datepicker -inline-']")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='calendar_views_categories_list']")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
	}
	
	@Test(priority=4)
	public void onTheClock() {
		driver.findElement(By.xpath("//a[@title='On the Clock']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("loader-panel")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("left")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("right")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
	}
	
	@Test(priority=5)
	public void reports() {
		driver.findElement(By.xpath("//a[@title='Reports']")).click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@tooltip='Add Contact']")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("generalReportList")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("listFavorites")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("report_right")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("generateReportImageButton")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
	}
	
	@Test(priority=6)
	public void contacts() {
		driver.findElement(By.xpath("//a[@title='Contacts']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@tooltip='Add Contact']")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnDisable")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
	}
	
	@Test(priority=7)
	public void documents() {
		driver.findElement(By.xpath("//a[@title='Documents']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'Home')]")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'View Options')]")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".x-tree-icon")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Date modified')]")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
	}
	
	@Test(priority=8)
	public void weeklyTimesheets() {
		driver.findElement(By.xpath("//a[@title='Weekly Timesheets']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("weekly")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("weekly")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("weekl2-footer")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
	}
	
	@Test(priority=9)
	public void dailyTimesheets() {
		driver.findElement(By.xpath("//a[@title='Daily Timesheets']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("entries")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("total-status")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateTimeCard light")));
	}

}
