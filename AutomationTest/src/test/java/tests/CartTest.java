package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver("chrome");
    }

    @Test
    public void testCart() throws InterruptedException {
        DriverFactory.getDriver().get("https://demoqa.com/");
        System.out.println("CartTest đang chạy trên Thread ID: " + Thread.currentThread().getId());

        // Cố tình dừng 3 giây để bạn KỊP CHỤP MÀN HÌNH 2 cửa sổ
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}