package browserlaunch1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Browserlaunch1 {

    public static void main(String[] args) {

        try (Playwright pw = Playwright.create()) {

            Browser browser = pw.firefox().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context = browser.newContext();

            Page page = context.newPage();

            page.navigate("https://www.facebook.com");

            page.waitForLoadState();

            page.locator("#email").fill("your_email");

            page.locator("#pass").fill("your_password");

            page.locator("[name='login']").click();

            page.waitForTimeout(5000);
        }
    }
}