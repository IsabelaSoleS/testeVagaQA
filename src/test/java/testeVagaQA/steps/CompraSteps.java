package testeVagaQA.steps;

import static org.junit.Assert.assertEquals;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Entao;

import testeVagaQA.page.CompraPO;
import testeVagaQA.test.BaseTest;

public class CompraSteps {

    private CompraPO compraPage;

    @Dado("que o usuário insira um produto no carrinho")
    public void acessarCarrinho() {
        compraPage = new CompraPO(BaseTest.driver);
    }

    @Quando("preencher os dados necessários para compra")
    public void preencherCompra() throws InterruptedException {
        compraPage.executarAcaoCompra("Isabela", "isabelasole@outlook.com", "Entregar na portaria do prédio");
    }

    @Entao("o sistema deve exibir uma mensagem de pedido realizado")
    public void validarCompra() {
        assertEquals("ORDER PLACED!", compraPage.validacaoCompra());

        BaseTest.tirarScreenshot("compra_sucesso");

        System.out.println("Compra efetuada com sucesso!");
    }
}