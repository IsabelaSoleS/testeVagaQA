package testeVagaQA.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProdutoPO extends BasePO {

    @FindBy(css = "a[href='/products']")
    public WebElement buttonProdutos;

    @FindBy(css = "a[href='/product_details/1']")
    public WebElement buttonVerProduto;

    @FindBy(id = "name")
    public WebElement inputNome;
    
    @FindBy(id ="email")
    public WebElement inputEmail;

    @FindBy(id = "review")
    public WebElement inputMensagem;

    @FindBy(id = "button-review")
    public WebElement buttonEnviar;

    public ProdutoPO(WebDriver driver) {
        super(driver);
    
    }

    public void executarAcaoAvaliacao(String nome, String email, String mensagem) throws InterruptedException{ 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(buttonProdutos));
        
        buttonProdutos.click();

        wait.until(ExpectedConditions.elementToBeClickable(buttonVerProduto));

        buttonVerProduto.click();

        escrever(inputNome, nome);
        escrever(inputEmail, email);
        escreverDevagar(inputMensagem, mensagem);

        wait.until(ExpectedConditions.elementToBeClickable(buttonEnviar));

        buttonEnviar.click();
    }

    public String validacaoAvaliacao() {

    WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement textoAvaliacao = wait.until(
        ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".alert-success.alert span")
        )
    );

    return textoAvaliacao.getAttribute("innerText").trim();
    }
}