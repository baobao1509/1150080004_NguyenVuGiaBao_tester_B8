package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductImagePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators Toolbar
    private By searchInput = By.id("toolbar-search-input");
    private By productFilterSelect = By.id("toolbar-product-filter");

    // Locators Picker (Custom Search Dropdown)
    private By pickerInput = By.id("product-picker-input");
    private By pickerListContainer = By.id("product-picker-list");
    private By suggestionItems = By.className("product-option");

    // Locators Form
    private By multiFileInput = By.id("upload-multi-files");
    private By createButton = By.id("btn-create-images");
    private By previewItems = By.className("product-image-preview-item");

    public ProductImagePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Chọn sản phẩm từ ProductPicker tùy chỉnh
     * @param productName Tên sản phẩm cần tìm
     */
    public void selectProductFromPicker(String productName) {
        // Đợi cho đến khi ô input không chỉ hiển thị mà còn ổn định (không bị stale)
        WebElement input = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(pickerInput)
        ));

        // Thử thực hiện, nếu vẫn stale thì thử lại 1 lần nữa (Retry)
        try {
            input.clear();
            input.sendKeys(productName);
        } catch (StaleElementReferenceException e) {
            input = wait.until(ExpectedConditions.visibilityOfElementLocated(pickerInput));
            input.clear();
            input.sendKeys(productName);
        }

        // Đợi danh sách gợi ý hiện ra
        wait.until(ExpectedConditions.visibilityOfElementLocated(pickerListContainer));

        // Tìm và chọn sản phẩm
        List<WebElement> options = driver.findElements(suggestionItems);
        for (WebElement option : options) {
            if (option.getText().toLowerCase().contains(productName.toLowerCase())) {
                option.click();
                break;
            }
        }

        // Đợi danh sách gợi ý đóng lại hoàn toàn
        wait.until(ExpectedConditions.invisibilityOfElementLocated(pickerListContainer));
    }

    /**
     * Upload nhiều file ảnh từ máy tính
     * @param filePaths Mảng các đường dẫn tuyệt đối đến file
     */
    public void uploadMultipleFiles(String[] filePaths) {
        // Nối các path bằng dấu xuống dòng \n để Selenium gửi nhiều file một lúc
        String allPaths = String.join("\n", filePaths);
        driver.findElement(multiFileInput).sendKeys(allPaths);

        // Đợi cho đến khi các ảnh preview hiện ra
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(previewItems));
    }

    public int getPreviewCount() {
        return driver.findElements(previewItems).size();
    }

    public void submitCreate() {
        // Click nút tạo
        driver.findElement(createButton).click();

        // Đợi cho đến khi Alert xuất hiện (tăng timeout lên vì upload ảnh lâu)
        WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(40));
        waitAlert.until(ExpectedConditions.alertIsPresent());

        // Lưu ý: Không thực hiện thêm bất kỳ lệnh findElement nào sau dòng này
        // cho đến khi alert được accept ở file Test.
    }

    /**
     * Kiểm tra xem ảnh của sản phẩm có xuất hiện trong bảng không (dùng toolbar filter)
     */
    public boolean verifyImageExistsInTable(String productName) {
        // 1. Tìm thẻ select
        WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(productFilterSelect));
        Select filter = new Select(selectElement);

        // 2. Lấy danh sách tất cả các options trong dropdown
        List<WebElement> options = filter.getOptions();
        boolean foundOption = false;

        // 3. Duyệt qua từng option để tìm cái chứa tên sản phẩm (không phân biệt hoa thường)
        for (WebElement option : options) {
            String optionText = option.getText();
            if (optionText.toLowerCase().contains(productName.toLowerCase())) {
                filter.selectByVisibleText(optionText); // Chọn bằng text đầy đủ (có cả ID)
                foundOption = true;
                break;
            }
        }

        if (!foundOption) {
            System.out.println("Không tìm thấy Option nào chứa tên: " + productName);
            return false;
        }

        // 4. Đợi bảng cập nhật và kiểm tra xem có ít nhất 1 cái ảnh hiện ra không
        try {
            // Đợi cho đến khi thẻ img xuất hiện trong bảng (DataTable)
            By tableImage = By.xpath("//table//img");
            return wait.until(ExpectedConditions.visibilityOfElementLocated(tableImage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public int getImageCountInTable() {
        // Tìm tất cả các thẻ img nằm trong bảng
        return driver.findElements(By.xpath("//table//img")).size();
    }

    public void deleteFirstImage() {
        // Lấy số lượng ảnh trước khi xóa để làm mốc so sánh
        int countBefore = getImageCountInTable();

        // Tìm nút Delete của hàng đầu tiên (Action column)
        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//button[contains(@class, 'btn-delete-image')])[1]")
        ));
        deleteBtn.click();

        wait.until(d -> getImageCountInTable() == countBefore - 1);
    }

}