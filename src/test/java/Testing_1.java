import com.microsoft.playwright.*;

public class Testing_1 {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page = browser.newPage();

            page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            page.locator("//input[@name='username']").fill("IUB");
            page.locator("//input[@name='password']").fill("YourPasswordHere");

            System.out.println("Filled username and password. Waiting 5 seconds before closing browser...");

            try {
                Thread.sleep(5000);  // ৫ সেকেন্ড অপেক্ষা
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            browser.close();
        }
    }
}
