package com.lambdatest.cucumber.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;

import org.openqa.selenium.support.FindBy;

/**
 * Page Object para la app de demo "Proverbial" de LambdaTest.
 * (https://prod-mobile-artefacts.lambdatest.com/assets/docs/proverbial_android.apk)
 *
 * Los IDs corresponden a los elementos de la app Android de demo.
 */
@DefaultUrl("https://lambdatest.github.io/sample-todo-app/")
public class TodoApp extends PageObject {

    @FindBy(id = "com.lambdatest.proverbial:id/color")
    WebElementFacade color;

    @FindBy(id = "com.lambdatest.proverbial:id/Text")
    WebElementFacade text;

    @FindBy(id = "com.lambdatest.proverbial:id/toast")
    WebElementFacade toast;

    @FindBy(id = "com.lambdatest.proverbial:id/notification")
    WebElementFacade notification;

    @FindBy(id = "com.lambdatest.proverbial:id/geoLocation")
    WebElementFacade geo;

    // ─── Acciones ────────────────────────────────────────────────────────────

    public void clickOnColor() throws InterruptedException {
        color.click();
    }

    public void clickOnText() throws InterruptedException {
        text.click();
    }

    public void clickOnNotification() throws InterruptedException {
        notification.click();
    }

    public void clickOnToast() throws InterruptedException {
        toast.click();
    }

    public void clickOnGeolocation() throws InterruptedException {
        geo.click();
    }
}
