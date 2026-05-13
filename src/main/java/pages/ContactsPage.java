package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactsPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public ContactsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @FindBy(xpath = "//button[normalize-space()='Create']")
    WebElement createBtn;

    @FindBy(xpath = "//input[@name='first_name']")
    WebElement firstName;

    @FindBy(xpath = "//input[@name='last_name']")
    WebElement lastName;

    @FindBy(xpath = "//input[@name='value']")
    WebElement email;

    @FindBy(xpath = "//label[text()='Category']/following::div[@name='category']")
    WebElement category;

    @FindBy(xpath = "//div[@name='status']")
    WebElement status;

    @FindBy(xpath = "//textarea[@name='description']")
    WebElement desc;

    @FindBy(xpath = "//button[.//i[contains(@class,'save icon')]]")
    WebElement saveBtn;

    
    // Highlight element
    public void highlight(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }


    // Click Create
    public void clickCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(createBtn));
        highlight(createBtn);
        createBtn.click();
    }


    // Enter First Name
    public void enterFirstName(String fname) {
        wait.until(ExpectedConditions.visibilityOf(firstName));
        highlight(firstName);
        firstName.sendKeys(fname);
    }


    // Enter Last Name
    public void enterLastName(String lname) {
        highlight(lastName);
        lastName.sendKeys(lname);
    }


    // Enter Email
    public void enterEmail(String mail) {
        highlight(email);
        email.sendKeys(mail);
    }


    // Select Category
    public void selectCategory(String categoryName) {
        highlight(category);
        category.click();

        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        org.openqa.selenium.By.xpath("//div[@name='category']//span[contains(text(),'" + categoryName + "')]")
                ));

        highlight(option);
        option.click();
    }


    // Select Status
    public void selectStatus(String statusName) {
        highlight(status);
        status.click();

        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        org.openqa.selenium.By.xpath("//div[@role='option']//span[contains(text(),'" + statusName + "')]")
                ));

        highlight(option);
        option.click();
    }


    // Enter Description
    public void enterDescription(String description) {
        highlight(desc);
        desc.sendKeys(description);
    }


    // Click Save
    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        highlight(saveBtn);
        saveBtn.click();
    }

}