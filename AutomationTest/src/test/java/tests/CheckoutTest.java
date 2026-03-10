package tests;
import org.testng.annotations.Test;

public class CheckoutTest {
    // Thuộc nhóm smoke VÀ regression
    @Test(groups = {"smoke", "regression"})
    public void testCheckoutSuccess() {
        System.out.println("CheckoutTest - testCheckoutSuccess đang chạy...");
    }

    // CHỈ thuộc nhóm regression
    @Test(groups = {"regression"})
    public void testCheckoutWithEmptyCart() {
        System.out.println("CheckoutTest - testCheckoutWithEmptyCart đang chạy...");
    }
}