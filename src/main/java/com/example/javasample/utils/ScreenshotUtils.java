package com.example.javasample.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

/**
 * 网页截图工具类
 *
 * @author Kylin
 */
@Component
public class ScreenshotUtils {

    /**
     * 浏览器类型枚举
     */
    public enum BrowserType {
        CHROME,
        FIREFOX
    }

    /**
     * 默认窗口宽度
     */
    private static final int DEFAULT_WIDTH = 1920;

    /**
     * 默认窗口高度
     */
    private static final int DEFAULT_HEIGHT = 1080;

    /**
     * 默认页面加载超时时间（秒）
     */
    private static final int DEFAULT_TIMEOUT_SECONDS = 30;

    /**
     * 生成网页截图并返回字节数组
     *
     * @param url 网页地址
     * @return PNG格式的截图字节数组
     */
    public static byte[] captureScreenshot(String url) {
        return captureScreenshot(url, BrowserType.CHROME);
    }

    /**
     * 生成网页截图并返回字节数组
     *
     * @param url         网页地址
     * @param browserType 浏览器类型
     * @return PNG格式的截图字节数组
     */
    public static byte[] captureScreenshot(String url, BrowserType browserType) {
        return captureScreenshot(url, browserType, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * 生成网页截图并返回字节数组
     *
     * @param url         网页地址
     * @param browserType 浏览器类型
     * @param width       窗口宽度
     * @param height      窗口高度
     * @return PNG格式的截图字节数组
     */
    public static byte[] captureScreenshot(String url, BrowserType browserType, int width, int height) {
        WebDriver driver = null;
        try {
            driver = createWebDriver(browserType, width, height);
            driver.get(url);
            waitForPageLoad(driver);
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    /**
     * 生成网页截图并保存到文件
     *
     * @param url      网页地址
     * @param filePath 保存文件路径
     * @return 截图文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToFile(String url, String filePath) throws IOException {
        return captureScreenshotToFile(url, BrowserType.CHROME, filePath);
    }

    /**
     * 生成网页截图并保存到文件
     *
     * @param url         网页地址
     * @param browserType 浏览器类型
     * @param filePath    保存文件路径
     * @return 截图文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToFile(String url, BrowserType browserType, String filePath) throws IOException {
        return captureScreenshotToFile(url, browserType, DEFAULT_WIDTH, DEFAULT_HEIGHT, filePath);
    }

    /**
     * 生成网页截图并保存到文件
     *
     * @param url         网页地址
     * @param browserType 浏览器类型
     * @param width       窗口宽度
     * @param height      窗口高度
     * @param filePath    保存文件路径
     * @return 截图文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToFile(String url, BrowserType browserType, int width, int height, String filePath) throws IOException {
        byte[] screenshotBytes = captureScreenshot(url, browserType, width, height);
        Path path = Path.of(filePath);
        Files.createDirectories(path.getParent());
        Files.write(path, screenshotBytes);
        return path.toFile();
    }

    /**
     * 生成网页截图并保存到临时文件
     *
     * @param url 网页地址
     * @return 截图临时文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToTempFile(String url) throws IOException {
        return captureScreenshotToTempFile(url, BrowserType.CHROME);
    }

    /**
     * 生成网页截图并保存到临时文件
     *
     * @param url         网页地址
     * @param browserType 浏览器类型
     * @return 截图临时文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToTempFile(String url, BrowserType browserType) throws IOException {
        return captureScreenshotToTempFile(url, browserType, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * 生成网页截图并保存到临时文件
     *
     * @param url         网页地址
     * @param browserType 浏览器类型
     * @param width       窗口宽度
     * @param height      窗口高度
     * @return 截图临时文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToTempFile(String url, BrowserType browserType, int width, int height) throws IOException {
        byte[] screenshotBytes = captureScreenshot(url, browserType, width, height);
        Path tempFile = Files.createTempFile("screenshot-", ".png");
        Files.write(tempFile, screenshotBytes);
        return tempFile.toFile();
    }

    /**
     * 创建WebDriver实例
     *
     * @param browserType 浏览器类型
     * @param width       窗口宽度
     * @param height      窗口高度
     * @return WebDriver实例
     */
    private static WebDriver createWebDriver(BrowserType browserType, int width, int height) {
        switch (browserType) {
            case FIREFOX:
                return createFirefoxDriver(width, height);
            case CHROME:
            default:
                return createChromeDriver(width, height);
        }
    }

    /**
     * 创建Chrome WebDriver
     *
     * @param width  窗口宽度
     * @param height 窗口高度
     * @return Chrome WebDriver
     */
    private static WebDriver createChromeDriver(int width, int height) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=" + width + "," + height);
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().setSize(new Dimension(width, height));
        return driver;
    }

    /**
     * 创建Firefox WebDriver
     *
     * @param width  窗口宽度
     * @param height 窗口高度
     * @return Firefox WebDriver
     */
    private static WebDriver createFirefoxDriver(int width, int height) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("-headless");
        WebDriver driver = new FirefoxDriver(options);
        driver.manage().window().setSize(new Dimension(width, height));
        return driver;
    }

    /**
     * 等待页面加载完成
     *
     * @param driver WebDriver实例
     */
    private static void waitForPageLoad(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
        // 额外等待一小段时间，确保动态内容加载完成
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
