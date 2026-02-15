// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.test_rest_template;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate; // Special Spring Boot test client for REST APIs
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * This is a Spring Boot test class for testing REST endpoints using TestRestTemplate.
 *
 * @SpringBootTest(webEnvironment = RANDOM_PORT):
 * - Boots up the full Spring application context for testing.
 * - Starts the embedded server on a random port (so tests don’t conflict with other apps).
 *
 * @AutoConfigureTestRestTemplate:
 * - Automatically configures a TestRestTemplate bean for making HTTP calls in tests.
 */
@AutoConfigureTestRestTemplate
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TestRestTemplateApplicationTests {

    // TestRestTemplate is injected by Spring.
    // It allows you to send HTTP requests to your REST endpoints during tests.
    @Autowired
    private TestRestTemplate testRestTemplate;

    /**
     * Basic smoke test:
     * Ensures that the Spring application context loads successfully.
     * If the context fails to start, this test will fail.
     */
    @Test
    void contextLoads() {
        // No logic needed here.
        // If the application context starts without errors, the test passes.
    }

    /**
     * Test #1: Verify the "/api/hello" endpoint.
     *
     * Steps:
     * 1. Use TestRestTemplate to send a GET request to "/api/hello".
     * 2. Capture the response as ResponseEntity<String>.
     * 3. Assert that the HTTP status is 200 (OK).
     * 4. Assert that the response body is "Hello World!".
     */
    @Test
    public void testSayHello() {
        // Step 1: Send GET request
        ResponseEntity<String> response = testRestTemplate
                .getForEntity("/api/hello", String.class);

        // Step 2: Verify response status and body
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Hello World!", response.getBody());
    }
}