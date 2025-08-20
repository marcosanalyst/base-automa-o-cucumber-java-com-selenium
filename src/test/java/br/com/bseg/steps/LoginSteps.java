package br.com.bseg.steps;

import br.com.bseg.pages.LoginPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.E;
import org.testng.Assert;

import java.io.IOException;
import java.util.Properties;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();
    private final Properties props = new Properties();

    public LoginSteps() {
        try (var is = getClass().getClassLoader().getResourceAsStream("config/config.properties")) {
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Não consegui ler config.properties", e);
        }
    }

    @Dado("que estou na página de login")
    public void abrirPagina() {
        loginPage.open(props.getProperty("baseUrl"));
    }

    @Quando("faço login com usuario {string} e senha {string}")
    public void facoLogin(String usuario, String senha) {
        loginPage.login(usuario, senha);
    }

    @Entao("devo ver a página de inventário")
    public void validoInventario() {
        Assert.assertTrue(loginPage.getCurrentUrl().contains("inventory"),
                "URL não contém /inventory");
    }
}
