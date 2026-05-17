package testeVagaQA.steps;

import static org.junit.Assert.assertEquals;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Entao;

import testeVagaQA.page.ContatoPO;
import testeVagaQA.test.BaseTest;

public class ContatoSteps {

    private ContatoPO contatoPage;

    @Dado("que o usuário acessa a página de contato")
    public void acessarContato() {
        contatoPage = new ContatoPO(BaseTest.driver);
    }

    @Quando("preencher todos os campos")
    public void preencherContato() throws InterruptedException {
        contatoPage.executarAcaoContato( "Isabela", "isabelasole@outlook.com", "Suporte", "Preciso de ajuda com o pedido 001");
    }

    @Entao("o sistema deve exibir mensagem de envio com sucesso")
    public void validarContato() {
        assertEquals("Success! Your details have been submitted successfully.", contatoPage.validacaoContato());

        BaseTest.tirarScreenshot("contato_sucesso");

        System.out.println("Ticket de contato enviado com sucesso!");
    }
}