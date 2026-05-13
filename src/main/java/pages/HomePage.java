//package pages;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//public class HomePage {
//	WebDriver driver;
//	public HomePage(WebDriver driver) {
//		this.driver=driver;
//		PageFactory.initElements(driver, this);
//	}
//	
//	@FindBy(xpath="//a[@href='/contacts']")
//	WebElement contact;
//	@FindBy(xpath="//a[@href='/companies']")
//	WebElement companies;
//	@FindBy(xpath="//a[@href='/deals']")
//	WebElement deal;
//	
//	public void conctactClick() {
//		contact.click();
//	}
//	public void companiesClick() {
//		companies.click();
//	}
//	public void dealsClick() {
//		deal.click();
//	}
//}


package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @FindBy(xpath = "//a[@href='/contacts']")
    WebElement contact;

    @FindBy(xpath = "//a[@href='/companies']")
    WebElement companies;

    @FindBy(xpath = "//a[@href='/deals']")
    WebElement deals;

    
    // Highlight Element
    public void highlight(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid blue'", element);
    }

    
    // Click Contacts
    public void contactClick() {
        wait.until(ExpectedConditions.elementToBeClickable(contact));
        highlight(contact);
        contact.click();
    }

    
    // Click Companies
    public void companiesClick() {
        wait.until(ExpectedConditions.elementToBeClickable(companies));
        highlight(companies);
        companies.click();
    }

    
    // Click Deals
    public void dealsClick() {
        wait.until(ExpectedConditions.elementToBeClickable(deals));
        highlight(deals);
        deals.click();
    }
}
