// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.test_rest_template;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * This is a Spring Boot REST Controller called MyRestController.
 *
 * @RestController:
 * - Marks this class as a REST controller.
 * - REST controllers return data (like JSON or plain text) instead of views (HTML pages).
 *
 * @RequestMapping("/api"):
 * - Sets the base URL path for all endpoints in this controller.
 * - All endpoints will start with "/api".
 */
@RestController
@RequestMapping("/api")
public class MyRestController {

    /**
     * Handles GET requests to "/api/hello".
     *
     * @GetMapping("/hello"):
     * - Maps HTTP GET requests at "/api/hello" to this method.
     *
     * ResponseEntity:
     * - Represents the full HTTP response (body + status code).
     * - Here, the body is "Hello World!" and the status code is 200 (OK).
     *
     * @return ResponseEntity<String> - A plain text message with HTTP status.
     */
    @GetMapping("/hello")
    public ResponseEntity<String> sayHello() {
        return new ResponseEntity<>("Hello World!", HttpStatus.OK);
    }
}