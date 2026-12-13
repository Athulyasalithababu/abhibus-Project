package pagepkg;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//div[@id='search-from']//input")   // From box
    WebElement fromField;

    @FindBy(xpath = "//*[@id=\"search-to\"]/div/div/div/div/div[2]/input")   // To box
    WebElement toField;

    @FindBy(xpath = "(//*[normalize-space(text())='Tomorrow'])[1]")   // Tomorrow button
    WebElement tomorrowButton;

    @FindBy(xpath = "//*[@id=\"search-button\"]/a")   // Search button
    WebElement searchButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void enterFrom(String from) {
        wait.until(ExpectedConditions.elementToBeClickable(fromField));
        fromField.click();
        fromField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        fromField.sendKeys(from);
        fromField.sendKeys(Keys.ENTER);
    }

    public void enterTo(String to) {
        wait.until(ExpectedConditions.elementToBeClickable(toField));
        toField.click();
        toField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        toField.sendKeys(to);
        toField.sendKeys(Keys.ENTER);
    }

    public void selectTomorrow() {
        wait.until(ExpectedConditions.elementToBeClickable(tomorrowButton));
        tomorrowButton.click();
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        searchButton.click();
    }
}
