import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WrongURLTest {

    @Test
    public void acessoUrlInvalidaTest() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/erro");

        assert !driver.getCurrentUrl().equals("https://www.saucedemo.com/");

        assert !driver.getTitle().equals("Swag Labs");

        boolean elementoExiste = driver.findElements(By.id("user-name")).size() > 0;
        assert !elementoExiste;

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }
}