package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    WebDriver driver;

    By nameInput = By.id("product-name");
    By priceInput = By.id("product-price");
    By quantityInput = By.id("product-quantity");
    By descriptionInput = By.id("product-description");
    By fileInput = By.id("file-img");
    By categoryDropDown = By.id("product-category");
    By submitBtn = By.id("btn-submit");
    By deleteBtn = By.id("btn-delete");
    private WebElement getEditButtonByName(String name) {
        String xpath = "//td[text()='" + name + "']/parent::tr//button[text()='Edit']";
        return driver.findElement(By.xpath(xpath));
    }
    private WebElement getDeleteButtonById(String name) {
        String xpath = "//td[text()='" + name + "']/parent::tr//button[text()='Delete']";
        return driver.findElement(By.xpath(xpath));
    }
    public ProductPage(WebDriver driver) { this.driver = driver; }

    // Xử lý IMG01: Upload nhiều ảnh
    public void uploadMultipleImages(String[] paths) {
        String allPaths = String.join("\n", paths);
        driver.findElement(fileInput).sendKeys(allPaths);
    }

    // Xử lý RB02: Kiểm tra nút xóa có hiện không
    public boolean isDeleteButtonDisplayed() {
        try {
            return driver.findElement(deleteBtn).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void createProduct(String name, int price, int quantity, String description, String localImagePath, String category) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(priceInput).sendKeys(String.valueOf(price));
        driver.findElement(quantityInput).sendKeys(String.valueOf(quantity));
        driver.findElement(descriptionInput).sendKeys(description);

        // CHÚ Ý: Gửi đường dẫn file vào input type='file' (fileInput)
        // chứ không phải ô textbox imageURL
        driver.findElement(fileInput).sendKeys(localImagePath);

        Select select = new Select(driver.findElement(categoryDropDown));
        select.selectByVisibleText(category);

        driver.findElement(submitBtn).click();
    }

    public String getFieldError(String fieldId) {
        By errorLocator = By.id("error-" + fieldId);
        return driver.findElement(errorLocator).getText();
    }
    public void searchProduct(String name){
        By searchLocator = By.id("search-product");
        driver.findElement(searchLocator).sendKeys(name);

    }
    public void updateProduct(String oldname,String name, int price, int quantity, String description, String image, String category){
        getEditButtonByName(oldname).click();
        driver.findElement(nameInput).clear();
        driver.findElement(priceInput).clear();
        driver.findElement(quantityInput).clear();
        driver.findElement(descriptionInput).clear();

        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(priceInput).sendKeys(String.valueOf(price));
        driver.findElement(quantityInput).sendKeys(String.valueOf(quantity));
        driver.findElement(descriptionInput).sendKeys(String.valueOf(description));
        Select select = new Select(driver.findElement(categoryDropDown));
        select.selectByVisibleText(category);
        driver.findElement(submitBtn).click();
    }
    public void deleteProduct(String name){
        getDeleteButtonById(name).click();
    }
    public boolean isProductDisplayed(String productName) {
        try {
            // Tìm ô <td> có chứa chính xác tên sản phẩm
            By productRow = By.xpath("//table//td[text()='" + productName + "']");
            // Đợi tối đa 5s để sản phẩm xuất hiện (vì frontend cần load lại API)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(productRow)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isProductInTable(String productName) {
        // Tìm tất cả các ô td trong bảng có chứa tên sản phẩm
        // Dùng findElements để không bị văng lỗi NoSuchElementException
        return driver.findElements(By.xpath("//table//td[text()='" + productName + "']")).size() > 0;
    }
}