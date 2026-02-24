package com.lambdatest;

import org.junit.AfterClass;
import org.junit.BeforeClass;

/**
 * Clase base para todos los tests.
 * Puede usarse para setup/teardown global si se requiere.
 */
public class LambdaTestSerenityTest {

    @BeforeClass
    public static void setUp() throws Exception {
        // Configuración previa a la suite (opcional)
    }

    @AfterClass
    public static void tearDown() throws Exception {
        // Limpieza posterior a la suite (opcional)
    }
}
