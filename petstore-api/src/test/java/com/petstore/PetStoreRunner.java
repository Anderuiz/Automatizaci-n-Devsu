package com.petstore;

import com.intuit.karate.junit5.Karate;
import org.junit.jupiter.api.BeforeAll;

/**
 * Runner principal de las pruebas de API PetStore con Karate.
 * Genera reportes HTML en target/karate-reports/
 */
class PetStoreRunner {

    @BeforeAll
    static void setup() {
        System.out.println("======================================");
        System.out.println(" Iniciando pruebas API PetStore");
        System.out.println(" URL: https://petstore.swagger.io/v2");
        System.out.println("======================================");
    }

    @Karate.Test
    Karate testPetStore() {
        return Karate.run("classpath:com/petstore/petstore.feature")
                     .outputCucumberJson(true)
                     .outputHtmlReport(true)
                     .outputJunitXml(true);
    }
}
