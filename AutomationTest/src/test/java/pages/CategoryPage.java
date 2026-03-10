package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPage {
    WebDriver driver;

    By addBtn = By.id("btn-submit");
    By nameInput = By.id("name");
    By errorMsg = By.className("alert-danger");

    By editBtn = By.id("btn-edit");

    private WebElement getEditButtonByName(String name) {
        String xpath = "//td[text()='" + name + "']/parent::tr//button[text()='Edit']";
        return driver.findElement(By.xpath(xpath));
    }
    private WebElement getDeleteButtonById(String name) {
        String xpath = "//td[text()='" + name + "']/parent::tr//button[text()='Delete']";
        return driver.findElement(By.xpath(xpath));
    }
    public CategoryPage(WebDriver driver) { this.driver = driver; }

    public void createCategory(String name) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(addBtn).click();
    }
    public void updateCategory(String name,String updatedName) {
        getEditButtonByName(name).click();
        driver.findElement(nameInput).clear();
        driver.findElement(nameInput).sendKeys(updatedName);
        driver.findElement(addBtn).click();
    }
    public void deleteCategory(String name) {
        getDeleteButtonById(name).click();
    }
    public void deleteCategoryConstrained(String name) {
        driver.get("http://localhost:5173/admin/products");

    }

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }
}