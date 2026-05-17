package testeVagaQA.steps;

import static org.junit.Assert.assertEquals;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Entao;

import testeVagaQA.page.ProdutoPO;
import testeVagaQA.test.BaseTest;

public class ProdutoSteps {

    private ProdutoPO produtoPage;

    @Dado("que o usuário acessa a página de um produto")
    public void acessarProdutos() {
        produtoPage = new ProdutoPO(BaseTest.driver);
    }

    @Quando("preencher todos os campos de dados e informações")
    public void preencherAvaliacao() throws InterruptedException {
        produtoPage.executarAcaoAvaliacao("Isabela", "isabelasole@outlook.com", "Produto muito bom!");
    }

    @Entao("o sistema deve exibir mensagem de avaliação enviada")
    public void validarAvaliacao() {
        assertEquals("Thank you for your review.", produtoPage.validacaoAvaliacao());

        BaseTest.tirarScreenshot("produto_sucesso");

        System.out.println("Avaliação enviada com sucesso!");
    }
}