package com.bookflighttestcases.pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.Bookflight.pom.Homepage;

public class testcases {

	WebDriver driver;
	
	@BeforeTest
	public void launchBrowser()
	{
		driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));
	}
	
	@Test
	public void searchFlightTickets() throws InterruptedException
	{
		Homepage homepage = new Homepage(driver); 
		homepage.closePopUp();
		homepage.clickRoundtripbtn();
		homepage.EnterFromCity("Pune");
		homepage.DestinationCity("Hyderabad");
		homepage.SelectDeparturedate();
		homepage.SelectReturnDate();
		homepage.ClickSearchButton();
	}
	
	@AfterTest
	public void closeBrowser()
	{
		driver.close();
	}
	
}
