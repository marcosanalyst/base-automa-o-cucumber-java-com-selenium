package br.com.bseg.pages;

import br.com.bseg.core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "user-name") private WebElement username;
    @FindBy(id = "password")  private WebElement password;
    @FindBy(id = "login-button") private WebElement btnLogin;

    public void open(String baseUrl){
        driver.get(baseUrl);
    }

    public void login(String user, String pass){
        username.clear();
        username.sendKeys(user);
        password.clear();
        password.sendKeys(pass);
        btnLogin.click();
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }
}
