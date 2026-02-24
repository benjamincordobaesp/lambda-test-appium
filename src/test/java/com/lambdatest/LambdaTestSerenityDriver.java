package com.lambdatest;

import java.net.URL;
import java.util.Iterator;

import net.thucydides.core.environment.SystemEnvironmentVariables;
import net.thucydides.core.util.EnvironmentVariables;
import net.thucydides.core.webdriver.DriverSource;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Driver personalizado que conecta Serenity BDD con LambdaTest App Automation.
 * Se registra en serenity.properties como "webdriver.provided.mydriver".
 */
public class LambdaTestSerenityDriver implements DriverSource {

    @Override
    public WebDriver newDriver() {
        EnvironmentVariables environmentVariables =
                SystemEnvironmentVariables.createEnvironmentVariables();

        // Entorno activo (single | rd_1 | rd_2 ...)
        String environment = System.getProperty("environment", "single");

        // Credenciales — variable de entorno tiene prioridad sobre serenity.properties
        String username = System.getenv("LT_USERNAME") != null
                ? System.getenv("LT_USERNAME")
                : environmentVariables.getProperty("lt.user", "YOUR_LT_USERNAME");

        String accessKey = System.getenv("LT_ACCESS_KEY") != null
                ? System.getenv("LT_ACCESS_KEY")
                : environmentVariables.getProperty("lt.key", "YOUR_LT_ACCESS_KEY");

        // App ID — lt://proverbial-android es la app de demo pública de LambdaTest
        String appId = System.getenv("LT_APP_ID") != null
                ? System.getenv("LT_APP_ID")
                : "lt://proverbial-android";

        String gridUrl = System.getenv("LT_GRID_URL") != null
                ? System.getenv("LT_GRID_URL")
                : environmentVariables.getProperty("lt.grid", "mobile-hub.lambdatest.com");

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("plugin",       "Serenity LambdaTest Plugin");
        capabilities.setCapability("isRealMobile", true);
        capabilities.setCapability("app",          appId);

        // Leer capabilities del serenity.properties
        // • Prefijo "lt_"              → se mapean quitando el prefijo
        // • Prefijo "environment.X."   → se aplican si X == environment activo
        @SuppressWarnings("unchecked")
        Iterator<String> it = environmentVariables.getKeys().iterator();
        while (it.hasNext()) {
            String key = it.next();

            // Omitir claves de conexión
            if (key.equals("lt.user") || key.equals("lt.key") || key.equals("lt.grid")) {
                continue;
            }

            if (key.startsWith("lt_")) {
                capabilities.setCapability(
                        key.replace("lt_", ""),
                        environmentVariables.getProperty(key));

            } else if (environment != null && key.startsWith("environment." + environment + ".")) {
                capabilities.setCapability(
                        key.replace("environment." + environment + ".", ""),
                        environmentVariables.getProperty(key));
            }
        }

        String url = "https://" + username + ":" + accessKey + "@" + gridUrl + "/wd/hub";
        System.out.println("[LambdaTest] Connecting to: https://" + username + ":***@" + gridUrl + "/wd/hub");
        System.out.println("[LambdaTest] App: " + appId);
        System.out.println("[LambdaTest] Capabilities: " + capabilities);
        try {
            return new RemoteWebDriver(new URL(url), capabilities);
        } catch (Exception e) {
            throw new RuntimeException("[LambdaTest] Failed to create RemoteWebDriver: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean takesScreenshots() {
        return false;
    }
}
