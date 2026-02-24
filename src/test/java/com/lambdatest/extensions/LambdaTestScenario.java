package com.lambdatest.extensions;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.apache.http.client.methods.HttpPatch;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import net.serenitybdd.core.webdriver.RemoteDriver;
import net.serenitybdd.core.webdriver.enhancers.AfterAWebdriverScenario;
import net.serenitybdd.core.webdriver.enhancers.BeforeAWebdriverScenario;
import net.thucydides.core.model.TestOutcome;
import net.thucydides.core.util.EnvironmentVariables;
import net.thucydides.core.webdriver.SupportedWebDriver;

/**
 * Extensión de Serenity que:
 * - BeforeAWebdriverScenario: agrega el nombre del test a las capabilities.
 * - AfterAWebdriverScenario:  actualiza el estado del test (passed/failed) en LambdaTest via API.
 *
 * Se registra automáticamente en serenity.properties:
 *   serenity.extension.packages = com.lambdatest.extensions
 */
public class LambdaTestScenario implements AfterAWebdriverScenario, BeforeAWebdriverScenario {

    // ─── AfterAWebdriverScenario ──────────────────────────────────────────────

    @Override
    public void apply(EnvironmentVariables environmentVariables,
                      TestOutcome testOutcome,
                      WebDriver driver) {

        if (driver == null || !RemoteDriver.isARemoteDriver(driver)) {
            return;
        }

        try {
            String sessionId = RemoteDriver.of(driver).getSessionId().toString();

            String username = System.getenv("LT_USERNAME");
            if (username == null) {
                username = environmentVariables.getProperty("lt.user");
            }

            String accessKey = System.getenv("LT_ACCESS_KEY");
            if (accessKey == null) {
                accessKey = environmentVariables.getProperty("lt.key");
            }

            String environment = System.getProperty("environment");

            URI uri = new URI("https://" + username + ":" + accessKey
                    + "@api.lambdatest.com/automation/api/v1/sessions/" + sessionId);

            HttpPatch patchRequest = new HttpPatch(uri);

            String result = "completed";
            if (testOutcome.isSuccess()) {
                result = "passed";
            } else if (testOutcome.isFailure() || testOutcome.isError() || testOutcome.isCompromised()) {
                result = "failed";
            }

            StringEntity entity;
            if (environment != null && environmentVariables.getKeys().contains(".name")) {
                entity = new StringEntity("{\"status_ind\":\"" + result + "\"}");
            } else {
                entity = new StringEntity("{\"name\":\""
                        + testOutcome.getStoryTitle() + " - " + testOutcome.getTitle()
                        + "\",\"status_ind\":\"" + result + "\"}");
            }

            patchRequest.setEntity(entity);
            HttpClientBuilder.create().build().execute(patchRequest);

        } catch (URISyntaxException | IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean isActivated(EnvironmentVariables environmentVariables) {
        return AfterAWebdriverScenario.super.isActivated(environmentVariables);
    }

    // ─── BeforeAWebdriverScenario ─────────────────────────────────────────────

    @Override
    public MutableCapabilities apply(EnvironmentVariables environmentVariables,
                                     SupportedWebDriver supportedWebDriver,
                                     TestOutcome testOutcome,
                                     MutableCapabilities mutableCapabilities) {
        // Inyectar el nombre del test como capability
        if (testOutcome != null) {
            mutableCapabilities.setCapability("name",
                    testOutcome.getStoryTitle() + " - " + testOutcome.getTitle());
        }
        return mutableCapabilities;
    }
}
