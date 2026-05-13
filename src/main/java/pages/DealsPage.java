package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DealsPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public DealsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    // Create Deal button
    @FindBy(xpath = "//button[text()='Create']")
    WebElement createDealBtn;

    // Title
    @FindBy(name = "title")
    WebElement titleInput;

    // Assigned dropdown
    @FindBy(xpath = "//div[@class='ui fluid selection dropdown']")
    WebElement assignedDropdown;

    // Status dropdown
    @FindBy(xpath = "//div[@name='status']")
    WebElement statusDropdown;

    // Probability
    @FindBy(name = "probability")
    WebElement probabilityInput;

    // Stage dropdown
    @FindBy(xpath = "//div[@name='stage']")
    WebElement stageDropdown;

    // Description
    @FindBy(name = "description")
    WebElement descriptionInput;

    // Save button
    @FindBy(xpath = "//button[text()='Save']")
    WebElement saveBtn;


    // Highlight element
    public void highlight(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid orange'", element);
    }


    // Click Create Deal
    public void clickCreateDeal() {
        wait.until(ExpectedConditions.elementToBeClickable(createDealBtn));
        highlight(createDealBtn);
        createDealBtn.click();
    }


    // Enter Title
    public void enterTitle(String title) {
        wait.until(ExpectedConditions.visibilityOf(titleInput));
        highlight(titleInput);
        titleInput.sendKeys(title);
    }


    // Select Assigned User
    public void selectAssignedTo() {
        wait.until(ExpectedConditions.elementToBeClickable(assignedDropdown));
        highlight(assignedDropdown);
        assignedDropdown.click();

        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.DOWN).sendKeys(Keys.ENTER).perform();
    }


    // Select Status
    public void selectStatus(String status) {

        highlight(statusDropdown);
        statusDropdown.click();

        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(text(),'" + status + "')]")
                ));

        highlight(option);
        option.click();
    }


    // Enter Probability
    public void enterProbability(String probability) {
        highlight(probabilityInput);
        probabilityInput.sendKeys(probability);
    }


    // Select Stage
    public void selectStage(String stage) {

        highlight(stageDropdown);
        stageDropdown.click();

        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(text(),'" + stage + "')]")
                ));

        highlight(option);
        option.click();
    }


    // Enter Description
    public void enterDescription(String description) {
        highlight(descriptionInput);
        descriptionInput.sendKeys(description);
    }


    // Click Save
    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        highlight(saveBtn);
        saveBtn.click();
    }

}