package com.example.demo.e2e;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;


import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
                  properties = "spring.test.mock.mockito=false")
public class PlaywrightE2ETest {
    private static Playwright playwright;
    private static Browser browser;
    private static Page page;

    @LocalServerPort
    private int port;

    @BeforeAll
    public static void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        page = browser.newPage();
    }

    @AfterAll
    public static void tearDown() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @Test
    public void homepageShouldContainWelcomeMessage() {
        page.navigate("http://localhost:" + port + "/");
        page.waitForSelector("body");
        String body = page.innerText("body");
        assertTrue(body.contains("Bienvenido"));
    }

    @Test
    public void healthEndpointShouldReturnUp() {
        page.navigate("http://localhost:" + port + "/actuator/health");
        page.waitForSelector("body");
        String text = page.innerText("body");
        assertTrue(text.contains("UP"));
    }
}
