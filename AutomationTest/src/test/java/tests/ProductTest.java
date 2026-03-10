package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CategoryPage;
import pages.LoginPage;
import pages.ProductPage;

import java.time.Duration;
public class ProductTest extends BaseTest {
    @Test(priority = 1,description = "PD01 - Create  Product")
    public void testCreateProduct() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/categories");
        categoryPage.createCategory("Electronics");
        driver.get("http://localhost:5173/admin/products");

        String filePath = "C:\\Users\\VICTUS\\Pictures\\Screenshots\\pho.png";
        productPage.createProduct("iphone 15",10000,5,"Điện thoại di động",filePath,"Electronics");

        WebDriverWait waitTable = new WebDriverWait(driver, Duration.ofSeconds(20));
        By productCell = By.xpath("//table//td[text()='" + "iphone 15" + "']");
        waitTable.until(ExpectedConditions.visibilityOfElementLocated(productCell));

        boolean isFound = productPage.isProductDisplayed("iphone 15");

        Assert.assertTrue(isFound, "Lỗi: Sản phẩm '" + "iphone 15" + "' không xuất hiện trong danh sách sau khi tạo!");
    }
    @Test(priority = 2,description = "PD02 - Field Validation")
    public void testFieldValidation() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/products");
        String filePath = "C:\\Users\\VICTUS\\Pictures\\Screenshots\\pho.png";
        productPage.createProduct("",10000,5,"Điện thoại di động",filePath,"Electronics");
        String nameError = productPage.getFieldError("product-name");
        Assert.assertEquals(nameError, "Tên sản phẩm không được để trống");
     }
    @Test(priority = 3,description = "PD03 - Search Product")
    public void testSearchProduct() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/products");
        productPage.searchProduct("iphone 15");
        By productRow = By.xpath("//table//td[text()='" + "iphone 15" + "']");
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        // 4. KHẲNG ĐỊNH (ASSERT): Kiểm tra xem nó có hiển thị không
        boolean isDisplayed = driver.findElement(productRow).isDisplayed();
        Assert.assertTrue(isDisplayed, "Lỗi: Không tìm thấy sản phẩm '" + "iphone 15" + "' sau khi search!");
    }
    @Test(priority = 4,description = "PD04 - Update Product")
    public void testUpdateProduct() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/products");
        productPage.updateProduct("iphone 15","iphone 16",10000,5,"Điện thoại di động","\"C:\\Users\\VICTUS\\Pictures\\Screenshots\\pho.png\"","Electronics");

        By productRow = By.xpath("//table//td[text()='" + "iphone 16" + "']");
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        boolean isDisplayed = driver.findElement(productRow).isDisplayed();
        Assert.assertTrue(isDisplayed, "Lỗi: Không tìm thấy sản phẩm '" + "iphone 15" + "' sau khi search!");
   }
    @Test(priority = 5,description = "PD05 - Delete Product")
    public void testdeleteProduct() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/products");
        productPage.deleteProduct("iphone 16");
        By productRow = By.xpath("//table//td[text()='" + "iphone 16" + "']");
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        boolean isDisplayed = driver.findElement(productRow).isDisplayed();
        Assert.assertTrue(isDisplayed, "Lỗi: Không tìm thấy sản phẩm '" + "iphone 16" + "' sau khi search!");
    }
    @Test(priority = 6, description = "PD06 - Negative Price")
    public void testNegativePrice() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/products");

        String filePath = "C:\\Users\\VICTUS\\Pictures\\Screenshots\\pho.png";
        String pName = "iphone 16 negative";
        // 1. Nhập giá -1
        productPage.createProduct(pName, -1, 5, "Mô tả", filePath, "Electronics");

        // 2. Đợi 3 giây để React xử lý
        try { Thread.sleep(3000); } catch (InterruptedException e) {}

        // 3. Kiểm tra xem nó có TRONG bảng không
        boolean isPresent = driver.findElements(By.xpath("//table//td[text()='" + pName + "']")).size() > 0;

        // 4. Khẳng định: Phải là FALSE (không có) thì mới đúng
        Assert.assertFalse(isPresent, "LỖI: Hệ thống vẫn cho lưu sản phẩm với GIÁ âm!");
    }

    @Test(priority = 7, description = "PD07 - Negative Quantity")
    public void testNegativeQuantity() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/products");

        String pName = "iphone 17 negative";
        String filePath = "C:\\Users\\VICTUS\\Pictures\\Screenshots\\pho.png";
        // 1. Nhập số lượng -1
        productPage.createProduct(pName, 10000, -1, "Điện thoại", filePath, "Electronics");

        // 2. Đợi 3 giây cho web xử lý
        try { Thread.sleep(3000); } catch (InterruptedException e) {}

        // 3. Kiểm tra xem nó có trong bảng không
        boolean isPresent = driver.findElements(By.xpath("//table//td[text()='" + pName + "']")).size() > 0;

        // 4. KHẲNG ĐỊNH: Test này PASS nếu sản phẩm KHÔNG xuất hiện (assertFalse)
        Assert.assertFalse(isPresent, "LỖI: Hệ thống vẫn cho lưu sản phẩm với SỐ LƯỢNG âm!");

        System.out.println("✅ Pass: Hệ thống đã chặn thành công không cho lưu số lượng âm.");
    }
}
