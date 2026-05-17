package testeVagaQA.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import org.openqa.selenium.Alert;

public class ContatoPO extends BasePO {

    @FindBy(css = "a[href='/contact_us']")
    public WebElement buttonContato;

    @FindBy(css = "input[data-qa='name']")
    public WebElement inputNome;
    
    @FindBy(css = "input[data-qa='email']")
    public WebElement inputEmail;

    @FindBy(css = "input[data-qa='subject']")
    public WebElement inputAssunto;

    @FindBy(id = "message")
    public WebElement inputMensagem;

    @FindBy(css = "input[data-qa='submit-button']")
    public WebElement buttonEnviarTicket;

    public ContatoPO(WebDriver driver) {
        super(driver);
    }

    public void executarAcaoContato(String nome, String email, String assunto, String mensagem) throws InterruptedException{ 
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(buttonContato));
        
        buttonContato.click();

        escrever(inputNome, nome);
        escrever(inputEmail, email);
        escrever(inputAssunto, assunto);
        escreverDevagar(inputMensagem, mensagem);

        wait.until(ExpectedConditions.elementToBeClickable(buttonEnviarTicket));

        buttonEnviarTicket.click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public String validacaoContato() {

    WebElement textoContato = driver.findElement(
        By.cssSelector(".status.alert.alert-success"));

    return textoContato.getText();
    }
}