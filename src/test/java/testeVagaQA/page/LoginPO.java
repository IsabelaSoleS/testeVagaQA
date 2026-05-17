package testeVagaQA.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testeVagaQA.test.BaseTest;

import java.time.Duration;


public class LoginPO extends BasePO {

    @FindBy(name = "email")
    public WebElement inputEmail;

    @FindBy(name = "password")
    public WebElement inputSenha;

    @FindBy(css = "button[data-qa='login-button']")
    public WebElement buttonLogin;

    public LoginPO(WebDriver driver) {
        super(driver);
    }

    public void executarAcaoLogin(String email, String senha) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(15));

        WebElement inputEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));

        escrever(inputEmail, email);

        WebElement inputSenha = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.name("password")));

        escrever(inputSenha, senha);

        WebElement buttonLogin = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-qa='login-button']")));

        Thread.sleep(1000);

        buttonLogin.click();
}

    public String validacaoLogin() {

    WebElement textoLogin = driver.findElement(
        By.cssSelector("a:has(.fa-user)")
    );

    return textoLogin.getText();
    }
}