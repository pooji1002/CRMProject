package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CasesPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public CasesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    // Elements
    @FindBy(xpath = "//button[text()='Create']")
    WebElement createBtn;

    @FindBy(xpath = "//input[@name='title']")
    WebElement title;

    @FindBy(xpath = "//div[@role='listbox' and contains(@class,'dropdown')]")
    WebElement assignDropdown;

    @FindBy(xpath = "//textarea[@name='description']")
    WebElement description;

    @FindBy(xpath = "//div[@name='type']")
    WebElement typeDropdown;

    @FindBy(xpath = "//div[@name='status']")
    WebElement statusDropdown;

    @FindBy(xpath = "//button[text()='Save']")
    WebElement saveBtn;

    // Highlight element
    public void highlight(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid blue'", element);
    }

    // Click Create
    public void clickCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(createBtn));
        highlight(createBtn);
        createBtn.click();
    }

    // Enter Title
    public void enterTitle(String caseTitle) {
        wait.until(ExpectedConditions.visibilityOf(title));
        highlight(title);
        title.sendKeys(caseTitle);
    }

    // Select Assign To
    public void selectAssignTo(String user) {

        wait.until(ExpectedConditions.elementToBeClickable(assignDropdown));
        highlight(assignDropdown);
        assignDropdown.click();

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'" + user + "')]")
                ));

        highlight(option);
        option.click();
    }

    // Enter Description
    public void enterDescription(String desc) {
        wait.until(ExpectedConditions.visibilityOf(description));
        highlight(description);
        description.sendKeys(desc);
    }

    // Select Type
    public void selectType(String typeName) {

        wait.until(ExpectedConditions.elementToBeClickable(typeDropdown));
        highlight(typeDropdown);
        typeDropdown.click();

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'" + typeName + "')]")
                ));

        highlight(option);
        option.click();
    }

    // Select Status
    public void selectStatus(String statusName) {

        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown));
        highlight(statusDropdown);
        statusDropdown.click();

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'" + statusName + "')]")
                ));

        highlight(option);
        option.click();
    }

    // Click Save
    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        highlight(saveBtn);
        saveBtn.click();
    }

    // Complete Case Creation
    public void createCase(String title, String user, String desc, String type, String status) {

        clickCreate();
        enterTitle(title);
        selectAssignTo(user);
        enterDescription(desc);
        selectType(type);
        selectStatus(status);
        clickSave();
    }
}