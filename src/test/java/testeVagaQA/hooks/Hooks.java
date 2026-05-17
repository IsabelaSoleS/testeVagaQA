package testeVagaQA.hooks;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import testeVagaQA.test.BaseTest;

public class Hooks {

    @BeforeAll
    public static void iniciar() throws InterruptedException{

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("user-data-dir=C:\\ChromeProfileTeste");

        System.setProperty("webdriver.chrome.driver", BaseTest.CAMINHO_DRIVER);

        BaseTest.driver = new ChromeDriver(options);

        BaseTest.driver.manage().window().maximize();

        BaseTest.driver.navigate().to("https://www.automationexercise.com/login");

        Thread.sleep(2000);

}

    @AfterAll
    public static void finalizar(){

        try {

            if(BaseTest.driver.findElements(
                By.cssSelector("a[href='/logout']")
            ).size() > 0){

                BaseTest.driver.findElement(
                    By.cssSelector("a[href='/logout']")
                ).click();
            }

        } catch (Exception e) {

            System.out.println("Usuário já estava deslogado.");

        } finally {

            if(BaseTest.driver != null){

                BaseTest.driver.quit();
            }
        }
    }
}