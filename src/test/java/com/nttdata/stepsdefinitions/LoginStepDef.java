package com.nttdata.stepsdefinitions;

import io.cucumber.java.es.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class LoginStepDef {

    private WebDriver driver;

    @Dado("que me encuentro en la página de login de Saucedemo")
    public void queMeEncuentroEnLaPaginaDeLoginDeSaucedemo() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @Cuando("inicio sesión con las credenciales usuario: {string} y contraseña: {string}")
    public void inicioSesionConLasCredencialesUsuarioYContrasena(String usuario, String password) {
        driver.findElement(By.id("user-name")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    @Entonces("valido que debería aparecer el título de {string}")
    public void validoQueDeberiaAparecerElTituloDe(String tituloEsperado) {
        String tituloActual = driver.findElement(By.className("title")).getText();
        Assert.assertEquals("El título no coincide", tituloEsperado, tituloActual);
    }

    @Y("también valido que al menos exista un item")
    public void tambienValidoQueAlMenosExistaUnItem() {
        List<WebElement> items = driver.findElements(By.className("inventory_item"));
        Assert.assertTrue("No se encontraron productos en la lista", items.size() > 0);
    }
}