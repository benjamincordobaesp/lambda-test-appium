package com.lambdatest.cucumber.steps;

import com.lambdatest.cucumber.pages.TodoApp;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Definición de steps Cucumber que interactúan con la app Proverbial de LambdaTest.
 * Serenity inyecta automáticamente el Page Object {@link TodoApp}.
 */
public class TodoAppSteps {

    TodoApp todo;

    @Given("^user is on the App home page$")
    public void user_already_on_home_page() {
        System.out.println("[Step] On Home page");
    }

    @When("^click on color element$")
    public void click_color() throws InterruptedException {
        todo.clickOnColor();
        System.out.println("[Step] Clicked Color button");
        Thread.sleep(3000);
    }

    @Then("^click on text element$")
    public void click_text() throws InterruptedException {
        todo.clickOnText();
        System.out.println("[Step] Clicked Text button");
        Thread.sleep(3000);
    }

    @Then("^click on notification element$")
    public void click_notification() throws InterruptedException {
        todo.clickOnNotification();
        System.out.println("[Step] Clicked Notification button");
        Thread.sleep(3000);
    }

    @Then("^click on toast element$")
    public void click_toast() throws InterruptedException {
        todo.clickOnToast();
        System.out.println("[Step] Clicked Toast button");
        Thread.sleep(3000);
    }

    @Then("^click on geolocation element$")
    public void click_geolocation() throws InterruptedException {
        todo.clickOnGeolocation();
        System.out.println("[Step] Clicked Geolocation button");
        Thread.sleep(3000);
    }
}
