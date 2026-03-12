package com.Bookflight.pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	
	WebDriver driver;
	
	public Homepage(WebDriver driver)
	{
		this.driver = driver;
	}
	

	By closebutton = By.xpath("//*[@data-cy='closeModal']");
	By roundtripbutton = By.xpath("//*[@data-cy='roundTrip']");
	By sfromcity = By.id("fromCity");
	By ssearchfrom = By.xpath("//*[@placeholder='From']");
	By destCity = By.id("toCity");
	By searchTo = By.xpath("//*[@placeholder='To']");
	By searchbutton = By.xpath("//*[@data-cy='submit']");

	
	public void closePopUp() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.findElement(closebutton).click();
		Thread.sleep(2000);
	}
	
	public void clickRoundtripbtn() throws InterruptedException
	{
		driver.findElement(roundtripbutton).click(); 
		Thread.sleep(2000);
	}
	public void EnterFromCity(String fromCity)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    driver.findElement(sfromcity).click();

	    WebElement search = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(ssearchfrom));

	    search.sendKeys(fromCity);

	    WebElement cityOption = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//p[contains(text(),'"+fromCity+"')]")));

	    cityOption.click();
	}
	
	public void DestinationCity(String toCity)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    driver.findElement(destCity).click();

	    WebElement search = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(searchTo));

	    search.sendKeys(toCity);

	    WebElement cityOption = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//p[contains(text(),'"+toCity+"')]")));

	    cityOption.click();
	}

	public void SelectDeparturedate()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(400,500)", "");
		driver.findElement(By.xpath("//*[@aria-label='Fri Mar 13 2026']")).click();
	}
	
	public void SelectReturnDate()
	{
		driver.findElement(By.xpath("//*[@aria-label='Wed Mar 18 2026']")).click();	
	}
	
	public void ClickSearchButton()
	{
		driver.findElement(searchbutton).click();
	}
} 
 