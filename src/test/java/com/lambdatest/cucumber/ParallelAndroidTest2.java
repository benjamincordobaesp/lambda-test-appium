package com.lambdatest.cucumber;

import com.lambdatest.LambdaTestSerenityTest;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner paralelo #2 — dispositivo rd_2 (OnePlus 9 Pro / Android 11).
 *
 * Uso:
 *   mvn verify -P parallel
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        tags     = "@single_feature"
)
public class ParallelAndroidTest2 extends LambdaTestSerenityTest {
}
