package stepdefinitions;

import base.TestBase;
import org.junit.jupiter.api.Test;
import pages.WebFormPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WebFormStep extends TestBase {
    @Test
    public void submitWebFormTest() {
        WebFormPage formPage = new WebFormPage(driver);
        formPage.openWebFormPage();


        formPage.enterText("John Doe");
        formPage.enterPassword("SecurePassword123");
        formPage.enterTextArea("Ceci est un commentaire.");
        formPage.selectOption("One"); // sélection d'une option dans le select


        formPage.clickSubmitButton();

        String message = formPage.getSuccessMessage();
        System.out.println(message);
        assertTrue(message.contains("You logged into a secure area!"),
                "Connexion échouée !");
    }

}
