package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.CategoryPage;
import pages.ProductPage;

import java.time.Duration;

public class AdminTest extends BaseTest {

    @Test(priority = 1, description = "RB01 - Admin access side")
    public void testAdminAccessSide() {
        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");

        wait.until(ExpectedConditions.urlContains("admin"));
        Assert.assertTrue(driver.getCurrentUrl().contains("admin"), "Lỗi: Admin không vào được trang quản trị!");

        boolean isSidebarVisible = driver.findElement(By.xpath("//a[contains(text(), 'Categories')]")).isDisplayed();
        Assert.assertTrue(isSidebarVisible, "Lỗi: Admin không thấy menu Sidebar quản trị!");

        driver.get("http://localhost:5173/admin/categories");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btn-submit")));

        boolean isCreateBtnVisible = driver.findElement(By.id("btn-submit")).isDisplayed();
        Assert.assertTrue(isCreateBtnVisible, "Lỗi: Admin không thấy nút Create trong trang quản trị!");
    }
    @Test(priority = 2, description = "RB02 - User access side (Check URL only)")
    public void testUserAccessUrl() {
        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("1150080004@sv.hcmunre.edu.vn", "az15092004");

        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/admin")));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("/admin"), "LỖI: User login thành công nhưng URL lại chứa '/admin'!");
    }
    @Test(priority = 3, description = "RB03 - Non permit access URL")
    public void testUserDirectAccessAdminUrl() {
        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("1150080004@sv.hcmunre.edu.vn", "az15092004");

        driver.get("http://localhost:5173/admin/categories");

        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/admin")));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("/admin"), "LỖI BẢO MẬT: User thường vẫn ở lại được URL Admin!");
    }
    @Test(priority = 4, description = "RB04 - Permit access URL")
    public void testAdminDirectAccessAdminUrl() {
        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");

        wait.until(ExpectedConditions.urlContains("/admin"));
        driver.get("http://localhost:5173/admin");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/admin"), "LỖI: Admin bị chặn truy cập URL quản trị hợp lệ!");
    }
    @Test(priority = 5, description = "RB05 - Non-login")
    public void testNonLogin() {
        driver.get("http://localhost:5173/admin");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login"), "LỖI: Admin bị chặn truy cập URL quản trị hợp lệ!");
    }
}