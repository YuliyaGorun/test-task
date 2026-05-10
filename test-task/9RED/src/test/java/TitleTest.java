import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TitleTest {

    @Test
    public void testPageTitleOnMultipleBrowsers() {
        String[] browsers = {"chromium", "firefox"};

        for (String browserType : browsers) {
            try (Playwright playwright = Playwright.create()) {

                Browser browser = switch (browserType) {
                    case "chromium" -> playwright.chromium().launch();
                    case "firefox" -> playwright.firefox().launch();
                    default -> throw new IllegalArgumentException("Unknown browser: " + browserType);
                };

                Page page = browser.newPage();
                page.navigate("https://playwright.dev/");

                String title = page.title();
                System.out.println("Browser: " + browserType + " | Title: " + title);

                assertTrue(title.contains("Playwright"),
                        "Заголовок страницы должен содержать 'Playwright'");

                browser.close();
            }
        }
    }
}
