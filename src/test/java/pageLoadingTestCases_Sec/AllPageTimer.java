package pageLoadingTestCases_Sec;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import config.BaseClass;

public class AllPageTimer extends BaseClass{
	String server = "Server 10V";

		@Test(dataProvider = "timerCreds")
		public void login(String email, String pword) {
			getServer(server);
			baseLogin(email, pword);
		}
		
		@Test(priority=2, enabled = true)
		public void dashBoard() {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("WidgetContainerDiv")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("btnSidebar")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("collapsedsidebarTimer")));
			System.out.println("Dashboard page loading");
		}
		
		@Test(priority=3,enabled = true)
		public void calendar() {
			driver.findElement(By.xpath("//a[@title='Calendar']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("calendar")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='air-datepicker -inline-']")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='calendar_views_categories_list']")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=4)
		public void onTheClock() {
			driver.findElement(By.xpath("//a[@title='On the Clock']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("loader-panel")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("left")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("right")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=5)
		public void reports() {
			driver.findElement(By.xpath("//a[@title='Reports']")).click();
			//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@tooltip='Add Contact']")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("generalReportList")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("listFavorites")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("report_right")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("generateReportImageButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=6)
		public void contacts() {
			driver.findElement(By.xpath("//a[@title='Contacts']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@tooltip='Add Contact']")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnDisable")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=7, enabled = false)
		public void documents() {
			driver.findElement(By.xpath("//a[@title='Documents']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'Home')]")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='tab']/descendant::*[contains(text(),'View Options')]")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".x-tree-icon")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Date modified')]")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=8)
		public void weeklyTimesheets() {
			driver.findElement(By.xpath("//a[@title='Weekly Timesheets']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("weekly")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("weekly")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("weekl2-footer")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("btnSidebar")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("collapsedsidebarTimer")));
		}
		
		@Test(priority=9)
		public void dailyTimesheets() {
			driver.findElement(By.xpath("//a[@title='Daily Timesheets']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("timer-container")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("entries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("total-status")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=10)
		public void myEntries() {
			driver.findElement(By.xpath("//a[@title='Manage My Entries']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".add-time")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".add-expense")));
			//time entries table
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("bodydiv")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submitButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("approveButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("deleteButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("fixdiv")));
			//expense entry table
			driver.findElement(By.id("expensetab")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("repeaterDiv")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("approveButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("deleteButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=11)
		public void teamEntries() {
			driver.findElement(By.xpath("//a[@title='Manage Team Entries']")).click();
			//time entries table
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("bodydiv")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submitButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("approveButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("deleteButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("fixdiv")));
			//expense entry table
			driver.findElement(By.id("expensetab")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("repeaterDiv")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("approveButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("deleteButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=12)
		public void recuringExpenses() {
			driver.findElement(By.xpath("//a[@title='Recurring Expenses']")).click();
			//time entries table
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".add-adjustment")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-datatable")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("repeaterDiv")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#grdMyEntries tbody")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#btnDisableRec")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));	
		}
		
		@Test(priority=13)
		public void timeOff() {
			driver.findElement(By.xpath("//a[@title='Time Off']")).click();
			//time entries table
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".add-timeoff")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mainContent")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submitButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("approveButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("rejectButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("AdminManagerAll")));
			//Blances tab
			driver.findElement(By.id("balanceTab")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("select2-ddlUserBalance-container")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#gridBalance thead tr")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#gridBalance tbody tr")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=14)
		public void approvals() {
			driver.findElement(By.xpath("//a[@title='Approvals']")).click();
			wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".fright div a")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fullWidthTableContainer")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("controls")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("modelInformation")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("scrollable-area")));
		}
		
		@Test(priority=15)
		public void lockTimePeriods() {
			driver.findElement(By.xpath("//a[@title='Lock Time Periods']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("calendarWrapper")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".d-flex a")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='leftButtons']/button")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='rightButtons']/button")));
		}
		
		@Test(priority=16)
		public void notes() {
			driver.findElement(By.xpath("//a[@title='Notes']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".d-flex a")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='leftButtons']/button")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='rightButtons']/button")));
		}
		
		@Test(priority=17)
		public void project() {
			driver.findElement(By.id("mnu_project-home")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".add-project")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("printButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("find")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exportBtn")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries_paginate")));
		}
		
		@Test(priority=18)
		public void client() {
			driver.findElement(By.id("mnu_client-home")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".add-project")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("printButton")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("find")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exportBtn")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("grdMyEntries_paginate")));
		}

}
