package com.nttdata.steps;

import com.nttdata.page.StorePage;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StoreSteps {

    private WebDriver driver;

    public StoreSteps(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Abrir el formulario de inicio de sesión
     */
    public void hacerClicEnIniciarSesion() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(StorePage.btnIniciarSesion)).click();
    }

    /**
     * Ingresar credenciales y enviar el formulario
     */
    public void ingresarCredenciales(String user, String pass) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement txtEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.txtEmail));
        txtEmail.clear();
        txtEmail.sendKeys(user);

        WebElement txtPass = driver.findElement(StorePage.txtPassword);
        txtPass.clear();
        txtPass.sendKeys(pass);

        driver.findElement(StorePage.btnSubmitLogin).click();
    }

    /**
     * Validar que el inicio de sesión fue exitoso una vez que me loguuee
     */
    public void validarLoginExitoso() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.lblAccountName));

        // Pausa de 2 segundos para visualizar la sesión iniciada antes de cerrar
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /*******************************Test 002 - Navegación******************************************/

    /**
     * Navegar a la Categoría y Subcategoría deseada
     * @param categoria Nombre de la categoría principal (ej: "CLOTHES")
     * @param subcategoria Nombre de la subcategoría (ej: "Men")
     */
    public void navegarACategoriaYSubcategoria(String categoria, String subcategoria) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);

        // 1. Mover el cursor sobre la categoría para desplegar el submenú (Hover)
        WebElement catElement = wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.categoryLink(categoria)));
        actions.moveToElement(catElement).perform();

        // 2. Hacer clic en la subcategoría deseada
        WebElement subCatElement = wait.until(ExpectedConditions.elementToBeClickable(StorePage.subcategoryLink(subcategoria)));
        subCatElement.click();

        // 3. Validar que la página cargada corresponde a la subcategoría
        WebElement tituloPagina = wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.lblCategoryTitle));
        Assert.assertTrue("No coincide la subcategoría esperada",
                tituloPagina.getText().equalsIgnoreCase(subcategoria));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}