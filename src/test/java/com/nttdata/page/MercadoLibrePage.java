package com.nttdata.page;

import org.openqa.selenium.By;

public class MercadoLibrePage {

    public static By logoHome = By.className("nav-logo");
    public static By searchInput = By.id("cb1-edit");
    public static By resultsContainer = By.cssSelector("ol.ui-search-layout, section.ui-search-results");
    public static By firstResultTitle = By.cssSelector("h2.ui-search-item__title, .ui-search-item__title");
}