package com.miniProject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class RoyalCaribbeanPage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Locators ---
    @FindBy(xpath = "//*[@id=\"root\"]/div[3]/div/div[2]/div[1]")
    WebElement closePopUp;

   // @FindBy(xpath = "//li[@id='global-nav-search-button']//a[@aria-label='Search']")
    @FindBy(xpath="/html/body/div[1]/div[1]/div/div/div/div[1]/header/nav/div/ul[4]/li[2]/search-bar-container/div/button")
    WebElement searchIcon;

    @FindBy(id = "search-bar-input")
    WebElement searchBox;

    @FindBy(xpath = "//span[contains(text(),'Rhapsody of the Seas | Cruise Ships | Royal Caribb')]")
    WebElement firstResult;

    @FindBy(xpath = "//a[@id='navigationMenuComponent-117388165-5']")
    WebElement bookNowBtn;

    // Filter Buttons
    @FindBy(xpath = "//button[@data-testid='date-filter-button']")
    WebElement cruiseDatesBtn;
    
    @FindBy(xpath = "//button[@class='BasicButton_root__1q129h20 BasicButton_fullColor__1q129h21 base_button__1hlpncd2 base_trigger__1hlpncd1 Footer_button__p496ei5']")
    WebElement applyBtnCD;

    @FindBy(xpath = "//button[@data-testid='departure-port-filter-button']//span[@class='FilterDropdown_content__1dloepy4']")
    WebElement departurePortBtn;
    
    @FindBy(xpath = "//button[@class='BasicButton_root__1q129h20 BasicButton_fullColor__1q129h21 base_button__1hlpncd2 base_trigger__1hlpncd1 Footer_button__p496ei5']")
    WebElement applyBtnDp;

    //@FindBy(xpath = "//button[@data-testid='destination-filter-button']")
    //WebElement destinationBtn;
    
    @FindBy(xpath="//button[@class='FilterDropdown_root__1dloepy0 base_button__1hlpncd2 base_trigger__1hlpncd1 FilterDropdown_regular__1dloepy1']")
    WebElement destinationBtn;
    
    
    @FindBy(xpath = "//button[@class='BasicButton_root__1q129h20 BasicButton_fullColor__1q129h21 base_button__1hlpncd2 base_trigger__1hlpncd1 Footer_button__p496ei5']")
    WebElement applyBtnDes;

    @FindBy(xpath = "//button[@data-testid='number-of-nights-filter-button']//span[@class='FilterDropdown_content__1dloepy4']")
    WebElement nightsFilterBtn;

    @FindBy(xpath = "//*[@id=\\\"filters_modal\\\"]/div[2]/span[2]/button[2]")
    WebElement applyBtnNyt;

    @FindBy(xpath = "//*[@id=\"results-dropdown-sort\"]/div[2]/div/button")
    WebElement sortDropdown;

    @FindBy(xpath = "//*[@id=\"results-dropdown-sort\"]/div[2]/div/div/div/ul/li[2]/p")
    WebElement lowToHighOption;

    @FindBy(xpath = "//*[@id=\"default\"]/div[2]/div[3]/div[1]/div/div[1]/div/span/span")
    WebElement resultCount;

    // --- Constructor ---
    public RoyalCaribbeanPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    // --- Actions ---
    public void handlePopUpAndSearch(String shipName) {
        wait.until(ExpectedConditions.visibilityOf(closePopUp)).click();
        searchIcon.click();
        wait.until(ExpectedConditions.visibilityOf(searchBox)).sendKeys(shipName + Keys.ENTER);
        wait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();
    }

    public void clickBookNow() {
        wait.until(ExpectedConditions.elementToBeClickable(bookNowBtn)).click();
    }

    public void applyCruiseDateFilter(int maxMonths) {
        wait.until(ExpectedConditions.elementToBeClickable(cruiseDatesBtn)).click();
        List<WebElement> months = driver.findElements(By.xpath("//button[@class='PillButton_root__xc1jc0 base_button__1hlpncd2 base_trigger__1hlpncd1 Year_eachMonth__qs7vkd3']"));
        
        int count = 0;
        for (WebElement month : months) {
            if (month.isDisplayed() && month.isEnabled() && month.getText().length() <= 4) {
                month.click();
                count++;
            }
            if (count == maxMonths) break;
        }
        applyBtnCD.click();
    }

    public void applyDeparturePort() {
        wait.until(ExpectedConditions.elementToBeClickable(departurePortBtn)).click();
        List<WebElement> ports = driver.findElements(By.xpath("//*[@id=\"filters_modal\"]/div[1]/div/div/div/div/div/button"));
		for(WebElement pt:ports) {
			if(pt.isEnabled()) {
				pt.click();
				break;
			}
		}
        applyBtnDp.click();
    }

    public void applyDestination() {
        wait.until(ExpectedConditions.elementToBeClickable(destinationBtn)).click();
        driver.findElement(By.xpath("//button[@data-testid='destination-pill-button-CARIB']")).click();
        applyBtnDes.click();
    }
    
    public void applyNoOfNyt(){
    	     wait.until(ExpectedConditions.elementToBeClickable(nightsFilterBtn)).click();
    	     List<WebElement> nightsSlot = driver.findElements(By.xpath("//button[@class='PillButton_root__xc1jc0 base_button__1hlpncd2 base_trigger__1hlpncd1']"));
    			for(WebElement nytBtn:nightsSlot) {
    				if(nytBtn.isEnabled()) {
    					nytBtn.click();
    					break;
    				}
    			}
         applyBtnDes.click();
    }

    public void sortByPriceLowToHigh() {
        wait.until(ExpectedConditions.visibilityOf(sortDropdown)).click();
        wait.until(ExpectedConditions.visibilityOf(lowToHighOption)).click();
    }

    public String getResultsCount() {
        return wait.until(ExpectedConditions.visibilityOf(resultCount)).getText();
    }
}
