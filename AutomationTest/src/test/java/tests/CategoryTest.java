package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CategoryPage;
import pages.LoginPage;
import pages.ProductPage;
import java.time.Duration;

public class CategoryTest extends BaseTest {

    @Test(priority = 1, description = "CT01 - Create Category")
    public void testCreateCategory() {
        LoginPage loginPage = new LoginPage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/categories");

        // Bước thực hiện: Nhập tên -> Lưu
        categoryPage.createCategory("Electronics");

        // Kết quả mong đợi: Danh mục mới xuất hiện trong danh sách
        // (Sử dụng hàm isProductDisplayed hoặc hàm tương tự để check text trên table)
        Assert.assertTrue(driver.getPageSource().contains("Electronics"), "Lỗi: Danh mục mới không xuất hiện!");
    }

    @Test(priority = 2, description = "CT02 - Create Duplicate")
    public void testDuplicateCategory() {
        LoginPage loginPage = new LoginPage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/categories");

        // Nhập tên đã tồn tại (Electronics đã tạo ở CT01)
        categoryPage.createCategory("Electronics");

        // Kết quả mong đợi: Hệ thống báo lỗi
        // Lưu ý: Message phải khớp với Backend (Category already exists! hoặc Tên danh mục đã tồn tại)
        Assert.assertTrue(categoryPage.getErrorMessage().contains("exists") || categoryPage.getErrorMessage().contains("tồn tại"),
                "Lỗi: Hệ thống không báo lỗi khi trùng tên!");
    }

    @Test(priority = 3, description = "CT03 - Update Category")
    public void testUpdateCategory() {
        LoginPage loginPage = new LoginPage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/categories");

        // Sửa Electronics thành Electronics2
        categoryPage.updateCategory("Electronics", "Electronics2");

        // Kết quả mong đợi: Thay đổi thành công
        Assert.assertTrue(driver.getPageSource().contains("Electronics2"), "Lỗi: Cập nhật tên không thành công!");
    }

    @Test(priority = 4, description = "CT04 - Delete Category")
    public void testDeleteCategory() {
        LoginPage loginPage = new LoginPage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/categories");

        String targetName = "Electronics2";
        // 1. Thực hiện hành động xóa
        categoryPage.deleteCategory(targetName);
        // 2. CHỖ QUAN TRỌNG: Đợi cho đến khi text đó KHÔNG CÒN xuất hiện trong bảng
        // Thay vì dùng getPageSource, ta đợi cho Element chứa text đó biến mất
        By rowLocator = By.xpath("//td[text()='" + targetName + "']");

        try {
            // Đợi tối đa 10s cho đến khi hàng đó biến mất (invisibility)
            wait.until(ExpectedConditions.invisibilityOfElementLocated(rowLocator));
            System.out.println("Danh mục đã biến mất khỏi giao diện.");
        } catch (Exception e) {
            // Nếu sau 10s vẫn thấy thì mới báo Fail
        }
        // 3. Kiểm tra lại lần cuối để chắc chắn
        boolean isStillExists = driver.findElements(rowLocator).size() > 0;
        Assert.assertFalse(isStillExists, "Lỗi: Danh mục '" + targetName + "' vẫn còn tồn tại sau khi xóa!");
    }

    @Test(priority = 5, description = "CT06 - Validation Category")
    public void testValidationCategory() {
        LoginPage loginPage = new LoginPage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));
        driver.get("http://localhost:5173/admin/categories");

        // Không nhập tên (null/rỗng) -> Enter
        categoryPage.createCategory("");

        // Kết quả mong đợi: Thông báo lỗi
        String error = categoryPage.getErrorMessage();
        Assert.assertNotNull(error, "Lỗi: Không có thông báo lỗi khi để trống tên!");
    }

    @Test(priority = 6, description = "CT05 - Delete Category (Constrained)")
    public void testDeleteCategoryConstrained() {
        LoginPage loginPage = new LoginPage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);
        ProductPage productPage = new ProductPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("admin"));

        driver.get("http://localhost:5173/admin/categories");
        categoryPage.createCategory("ConstrainedCat");

        driver.get("http://localhost:5173/admin/products");
        productPage.createProduct("iphone Constraint", 1000, 1, "Desc", "C:\\Users\\VICTUS\\Pictures\\Screenshots\\pho.png", "ConstrainedCat");

        driver.get("http://localhost:5173/admin/categories");
        categoryPage.deleteCategory("ConstrainedCat");

        Assert.assertTrue(categoryPage.getErrorMessage().length() > 0, "Lỗi: Hệ thống không hiển thị thông báo ràng buộc!");
    }
}