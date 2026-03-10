package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductImagePage;
import pages.ProductPage;

import java.time.Duration;

public class ProductImageTest extends BaseTest {

    @Test(priority = 1, description = "IMG01 - Upload nhiều ảnh cho 1 sản phẩm qua Picker")
    public void testUploadMultipleImagesForProduct() {
        LoginPage loginPage = new LoginPage(driver);
        ProductImagePage imagePage = new ProductImagePage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/products");
        WebDriverWait waitTable = new WebDriverWait(driver, Duration.ofSeconds(20));

        String filePath = "C:\\Users\\VICTUS\\Pictures\\Screenshots\\pho.png";
        productPage.createProduct("iphone 15",10000,5,"Điện thoại di động",filePath,"Electronics");

        By productCell = By.xpath("//table//td[text()='" + "iphone 15" + "']");
        waitTable.until(ExpectedConditions.visibilityOfElementLocated(productCell));

        driver.get("http://localhost:5173/admin/product-images");

        String targetProduct = "iphone 15";
        imagePage.selectProductFromPicker(targetProduct);

        String[] photos = {
                "C:\\Users\\VICTUS\\Pictures\\Screenshots\\5.3.1.jpg",
                "C:\\Users\\VICTUS\\Pictures\\Screenshots\\5.3.3.jpg"
        };

        imagePage.uploadMultipleFiles(photos);
        Assert.assertEquals(imagePage.getPreviewCount(), 2, "Lỗi: Số lượng ảnh preview không đúng!");

        imagePage.submitCreate();
        Alert alert = driver.switchTo().alert();
        Assert.assertTrue(alert.getText().contains("thành công"));
        alert.accept();

        Assert.assertTrue(imagePage.verifyImageExistsInTable(targetProduct),
                "Lỗi: Không tìm thấy ảnh của " + targetProduct + " trong danh sách!");
    }
    @Test(priority = 2, description = "IMG02 - Delete Single Image")
    public void testDeleteSingleImage() {
        LoginPage loginPage = new LoginPage(driver);
        ProductImagePage imagePage = new ProductImagePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/product-images");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        String targetProduct = "iphone 15";
        imagePage.selectProductFromPicker(targetProduct);
        int countBefore = imagePage.getImageCountInTable();
        Assert.assertTrue(countBefore > 0, "Lỗi: Không có hình ảnh nào của " + targetProduct + " để thực hiện test xóa!");

        imagePage.deleteFirstImage();

        int countAfter = imagePage.getImageCountInTable();

        Assert.assertEquals(countAfter, countBefore - 1,
                "Lỗi: Hình ảnh không biến mất hoặc số lượng ảnh không thay đổi sau khi xóa!");

        System.out.println("Xóa ảnh thành công. Số lượng ảnh còn lại: " + countAfter);
    }
    @Test(priority = 3, description = "IMG03 - Invalid File Type (EXPECTED FAIL)")
    public void testUploadInvalidFileType() {
        LoginPage loginPage = new LoginPage(driver);
        ProductImagePage imagePage = new ProductImagePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/product-images");

        imagePage.selectProductFromPicker("iphone 15");

        String txtPath = "C:\\Users\\VICTUS\\Documents\\test.txt";
        imagePage.uploadMultipleFiles(new String[]{txtPath});

        boolean isErrorVisible = driver.findElements(By.id("invalid-file-error")).size() > 0;

        Assert.assertTrue(isErrorVisible, "FAIL: Hệ thống không hiển thị thông báo lỗi khi người dùng chọn sai định dạng file (.txt)!");
    }
    @Test(priority = 4, description = "IMG04 - Large File Size (>10MB) (EXPECTED FAIL)")
    public void testUploadLargeFileSize() {
        LoginPage loginPage = new LoginPage(driver);
        ProductImagePage imagePage = new ProductImagePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/product-images");

        imagePage.selectProductFromPicker("iphone 15");

        String heavyFilePath = "D:\\heavy_photo_20MB.jpg";
        imagePage.uploadMultipleFiles(new String[]{heavyFilePath});

        driver.findElement(By.id("btn-create-images")).click();

        String expectedError = "Image file size exceeds the allowed limit of 10MB!";

        boolean isErrorDisplayed = driver.findElements(By.xpath("//*[contains(text(), '" + expectedError + "')]")).size() > 0;

        Assert.assertTrue(isErrorDisplayed,
                "FAIL: Hệ thống không hiển thị thông báo lỗi '" + expectedError + "' khi upload file quá dung lượng. " +
                        "Điều này cho thấy hệ thống đang thiếu validation về dung lượng file ở mức UI/Backend.");
    }
}