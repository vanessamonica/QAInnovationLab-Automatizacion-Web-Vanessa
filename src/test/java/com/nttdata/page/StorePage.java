package com.nttdata.page;

import org.openqa.selenium.By;

public class StorePage {

    // Login
    public static By btnIniciarSesion = By.cssSelector(".user-info a");
    public static By txtEmail = By.id("field-email");
    public static By txtPassword = By.id("field-password");
    public static By btnSubmitLogin = By.id("submit-login");

    // Validaciones Login
    public static By lblAccountName =
            By.cssSelector("a.account span.hidden-sm-down, a.logout");

    /******************************* Test 002 - Navegacion *******************************/

    // Categoría principal
    public static By categoryLink(String categoria) {
        return By.xpath(
                "//div[@id='_desktop_top_menu']//a[contains(normalize-space(.), '"
                        + categoria + "')]"
        );
    }

    // Subcategoría
    public static By subcategoryLink(String subcategoria) {
        return By.xpath(
                "//div[@id='_desktop_top_menu']//a[contains(normalize-space(.), '"
                        + subcategoria + "')]"
        );
    }

    // Título principal
    public static By lblCategoryTitle = By.cssSelector("h1.h1");
}