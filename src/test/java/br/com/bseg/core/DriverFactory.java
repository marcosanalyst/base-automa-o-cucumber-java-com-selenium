package br.com.bseg.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            String browser = System.getProperty("browser",
                    System.getenv().getOrDefault("BROWSER", "chrome")).toLowerCase();

            switch (browser) {
                case "edge" -> {
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions options = new EdgeOptions();
                    DRIVER.set(new org.openqa.selenium.edge.EdgeDriver(options));
                }
                default -> {
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    DRIVER.set(new org.openqa.selenium.chrome.ChromeDriver(options));
                }
            }
            DRIVER.get().manage().window().maximize();
        }
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
