package testeVagaQA.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePO {
    protected WebDriver driver;

    public BasePO(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void escrever(WebElement elemento, String texto){
        elemento.clear();
        elemento.sendKeys(texto);
    }

    public void escreverDevagar(WebElement elemento, String texto) throws InterruptedException {
        elemento.clear();
        
        for(char letra : texto.toCharArray()){
            elemento.sendKeys(String.valueOf(letra));

            Thread.sleep(100);
        }
    }
}
