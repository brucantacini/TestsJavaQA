import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WrongURLTest {

    @Test
    public void acessoUrlInvalidaTest() {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/erro");

        // Aguarda um pouco para garantir carregamento
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Validação: URL não deve ser a página principal
        assert !driver.getCurrentUrl().equals("https://www.saucedemo.com/");

        // Validação mais segura: não deve estar na inventory (não logou)
        assert !driver.getCurrentUrl().contains("inventory");

        driver.quit();
    }
}