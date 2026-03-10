package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import java.time.Duration;

public class LogoutTest extends BaseTest {

    @Test(priority = 1, description = "LG01 - Logout success")
    public void testLogoutSuccess() {
        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("/admin"));
        driver.findElement(By.xpath("//button[text()='Logout']")).click();

        wait.until(ExpectedConditions.urlContains("/login"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, "http://localhost:5173/login", "Lỗi: Không quay về đúng trang Login!");

        boolean isEmailEmpty = driver.findElement(By.id("email")).getAttribute("value").isEmpty();
        Assert.assertTrue(isEmailEmpty, "Lỗi: Ô email không trống sau khi đăng xuất!");

        driver.get("http://localhost:5173/admin/products");
        wait.until(ExpectedConditions.urlContains("/login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), "LỖI BẢO MẬT: Đã logout nhưng vẫn vào được trang Admin!");
    }

    @Test(priority = 2, description = "LG02 - Completely logout (Check Back button)")
    public void testBackBtnAfterLogout() {
        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage.login("giabaodongthanh@gmail.com", "az15092004");
        wait.until(ExpectedConditions.urlContains("/admin"));
        driver.findElement(By.xpath("//button[text()='Logout']")).click();
        wait.until(ExpectedConditions.urlContains("/login"));

        driver.navigate().back();

        try {
            wait.until(ExpectedConditions.urlContains("/login"));
        } catch (Exception e) {
        }

        String finalUrl = driver.getCurrentUrl();
        Assert.assertTrue(finalUrl.contains("/login"), "LỖI BẢO MẬT: Nhấn nút Back vẫn quay lại được trang quản trị!");
        System.out.println("✅ LG02 Pass: Đã đăng xuất triệt để.");
    }
}