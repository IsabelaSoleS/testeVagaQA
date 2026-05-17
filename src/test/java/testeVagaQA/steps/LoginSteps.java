package testeVagaQA.steps;

import static org.junit.Assert.assertEquals;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Entao;

import testeVagaQA.page.LoginPO;
import testeVagaQA.test.BaseTest;

public class LoginSteps {

    private LoginPO loginPage;

    @Dado("que o usuário acessa a página de login")
    public void acessarPaginaLogin() {
        loginPage = new LoginPO(BaseTest.driver);
    }

    @Quando("preencher um email e senha válidos")
    public void preencherCredenciais() throws InterruptedException {
        loginPage.executarAcaoLogin("isabelasole@outlook.com", "teste123");
    }

    @Entao("o sistema deve exibir a mensagem de login efetuado com sucesso")
    public void validarLogin() {
        assertEquals( "Logged in as Isabela Sole",loginPage.validacaoLogin());

        BaseTest.tirarScreenshot("login_sucesso");

        System.out.println("Login efetuado com sucesso!");
    }
}