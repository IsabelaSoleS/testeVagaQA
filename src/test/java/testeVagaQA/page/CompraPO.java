package testeVagaQA.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CompraPO extends BasePO {

    @FindBy(css = "button.cart")
    public WebElement buttonAddCarrinho;

    @FindBy(css = "a[href='/view_cart']")
    public WebElement buttonVerCarrinho;

    @FindBy(css = ".btn.btn-default.check_out")
    public WebElement buttonCheckout;

    @FindBy(name = "message")
    public WebElement inputMensagem1;

    @FindBy(css = "a[href='/payment']")
    public WebElement buttonComprar;

    @FindBy(name = "name_on_card")
    public WebElement inputNomeCartao;

    @FindBy(name = "card_number")
    public WebElement inputNumeroCartao; 
    
    @FindBy(name = "cvc")
    public WebElement inputCVC;

    @FindBy(name = "expiry_month")
    public WebElement inputMesValidade;

    @FindBy(name = "expiry_year")
    public WebElement inputAnoValidade;

    @FindBy(id = "submit")
    public WebElement buttonFinalizarCompra;

    public CompraPO(WebDriver driver) {
        super(driver);
    
    }


    public void executarAcaoCompra(String nome, String email, String mensagem) throws InterruptedException{ 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(buttonAddCarrinho));

        buttonAddCarrinho.click();

        wait.until(ExpectedConditions.elementToBeClickable(buttonVerCarrinho));

        buttonVerCarrinho.click();

        wait.until(ExpectedConditions.elementToBeClickable(buttonCheckout));

        buttonCheckout.click();

        Thread.sleep(1000);

        escreverDevagar(inputMensagem1, mensagem);

        buttonComprar.click();

        Thread.sleep(1000);

        escrever(inputNomeCartao, nome);
        escrever(inputNumeroCartao, "1234567890123456");
        escrever(inputCVC, "123");
        escrever(inputMesValidade, "12");
        escrever(inputAnoValidade, "2025");

        wait.until(ExpectedConditions.elementToBeClickable(buttonFinalizarCompra));

        buttonFinalizarCompra.click();

    }

    public String validacaoCompra() {

    WebElement textoCompra = driver.findElement(
        By.cssSelector("h2[data-qa='order-placed']"));

    return textoCompra.getText();
    
    }
}