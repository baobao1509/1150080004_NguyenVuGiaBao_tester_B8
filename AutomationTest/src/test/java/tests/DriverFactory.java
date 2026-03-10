package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    // ThreadLocal: Đảm bảo mỗi thread khi chạy song song sẽ có một biến driver RỜI RẠC
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    // Khởi tạo driver
    public static void initDriver(String browser) {
        WebDriver driver;
        // Tập trung cấu hình cho Chrome theo yêu cầu cơ bản
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup(); // Bỏ dòng này nếu bạn dùng Selenium >= 4.6
            driver = new ChromeDriver();
        } else {
            // Mặc định là Chrome nếu truyền sai
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();

        // Gán driver vừa tạo vào ThreadLocal cho luồng hiện tại
        tlDriver.set(driver);
    }

    // Lấy driver ra để sử dụng trong các class Test
    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    // Tắt trình duyệt và xóa dữ liệu trong ThreadLocal
    public static void quitDriver() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove(); // Rất quan trọng: Xóa để tránh tràn bộ nhớ (memory leak)
        }
    }
}