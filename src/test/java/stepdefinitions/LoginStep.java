// Fichier : src/test/java/stepdefinitions/LoginTest.java
package stepdefinitions;

import base.TestBase;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginStep extends TestBase {
    @Test
    public void loginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");
        loginPage.clickLoginButton();
        String message = loginPage.getSuccessMessage();
        System.out.println(message);
        assertTrue(message.contains("You logged into a secure area!"),
                "Connexion échouée !");
    }
}
