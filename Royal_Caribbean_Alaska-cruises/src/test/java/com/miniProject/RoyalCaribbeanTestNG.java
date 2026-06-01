package com.miniProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class RoyalCaribbeanTestNG {
    WebDriver driver;
    RoyalCaribbeanPage cruisePage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        cruisePage = new RoyalCaribbeanPage(driver);
    }

    @Test(priority = 1)
    public void launchAndSearch() {
        driver.get("https://www.royalcaribbean.com/alaska-cruises");
        cruisePage.handlePopUpAndSearch("Rhapsody of the Seas");
        System.out.println("Ship Selected");
    }

    @Test(priority = 2)
    public void navigateToBooking() {
        Set<String> windowIds = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowIds);
        driver.switchTo().window(windowList.get(1)); // Switch to child window
        
        cruisePage.clickBookNow();
        System.out.println("Book Now Clicked");
    }

    @Test(priority = 3)
    public void filterAndSort() {
        cruisePage.applyCruiseDateFilter(4);
        cruisePage.applyDeparturePort();
        cruisePage.applyDestination();
        cruisePage.applyNoOfNyt();  
        
        cruisePage.sortByPriceLowToHigh();
        System.out.println("Filters and Sorting Applied");
    }

    @Test(priority = 4)
    public void printResults() {
        String count = cruisePage.getResultsCount();
        System.out.println("Cruise Results Count : " + count);
    }

    @AfterClass
    public void tearDown() throws Exception {
        Thread.sleep(3000);
        driver.quit();
    }
}
