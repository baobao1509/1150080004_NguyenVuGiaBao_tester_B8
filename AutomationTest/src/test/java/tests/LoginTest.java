package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    @BeforeMethod
    public void setUp() {
        // Gọi Factory để khởi tạo trình duyệt trước mỗi test
        DriverFactory.initDriver("chrome");
    }

    @Test
    public void testLogin() throws InterruptedException {
        // Gọi Factory để lấy driver và mở web
        DriverFactory.getDriver().get("https://www.saucedemo.com/");
        System.out.println("LoginTest đang chạy trên Thread ID: " + Thread.currentThread().getId());

        // Cố tình dừng 3 giây để bạn KỊP CHỤP MÀN HÌNH 2 cửa sổ
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        // Đóng trình duyệt sau khi test xong
        DriverFactory.quitDriver();
    }
}