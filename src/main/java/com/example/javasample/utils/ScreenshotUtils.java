package com.example.javasample.utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.ScreenshotType;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 网页截图工具类（基于Playwright，无需外部浏览器驱动）
 *
 * @author Kylin
 */
@Component
public class ScreenshotUtils {

    /**
     * 默认超时时间（毫秒）
     */
    private static final double DEFAULT_TIMEOUT = 30000;

    /**
     * 默认页面加载等待时间（毫秒）
     */
    private static final int DEFAULT_WAIT_AFTER_LOAD = 1000;

    /**
     * 生成网页截图并返回字节数组
     *
     * @param url 网页地址
     * @return PNG格式的截图字节数组
     */
    public static byte[] captureScreenshot(String url) {
        return captureScreenshot(url, false);
    }

    /**
     * 生成网页截图并返回字节数组
     *
     * @param url      网页地址
     * @param fullPage 是否截取整页（滚动到底部）
     * @return PNG格式的截图字节数组
     */
    public static byte[] captureScreenshot(String url, boolean fullPage) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(true)
            );
            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions()
                            .setViewportSize(1920, 1080)
            );
            Page page = context.newPage();
            page.setDefaultTimeout(DEFAULT_TIMEOUT);

            page.navigate(url);
            page.waitForLoadState(LoadState.NETWORKIDLE);
            page.waitForTimeout(DEFAULT_WAIT_AFTER_LOAD);

            return page.screenshot(
                    new Page.ScreenshotOptions()
                            .setFullPage(fullPage)
                            .setType(ScreenshotType.PNG)
            );
        }
    }

    /**
     * 生成网页截图并返回输入流
     *
     * @param url 网页地址
     * @return PNG格式的截图输入流
     */
    public static InputStream captureScreenshotAsStream(String url) {
        return new ByteArrayInputStream(captureScreenshot(url));
    }

    /**
     * 生成网页截图并返回输入流
     *
     * @param url      网页地址
     * @param fullPage 是否截取整页
     * @return PNG格式的截图输入流
     */
    public static InputStream captureScreenshotAsStream(String url, boolean fullPage) {
        return new ByteArrayInputStream(captureScreenshot(url, fullPage));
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
        return captureScreenshotToFile(url, false, filePath);
    }

    /**
     * 生成网页截图并保存到文件
     *
     * @param url      网页地址
     * @param fullPage 是否截取整页
     * @param filePath 保存文件路径
     * @return 截图文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToFile(String url, boolean fullPage, String filePath) throws IOException {
        byte[] screenshotBytes = captureScreenshot(url, fullPage);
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
        return captureScreenshotToTempFile(url, false);
    }

    /**
     * 生成网页截图并保存到临时文件
     *
     * @param url      网页地址
     * @param fullPage 是否截取整页
     * @return 截图临时文件
     * @throws IOException 文件写入异常
     */
    public static File captureScreenshotToTempFile(String url, boolean fullPage) throws IOException {
        byte[] screenshotBytes = captureScreenshot(url, fullPage);
        Path tempFile = Files.createTempFile("screenshot-", ".png");
        Files.write(tempFile, screenshotBytes);
        return tempFile.toFile();
    }

    /**
     * 生成网页截图并保存到指定路径（直接使用Playwright的saveScreenshot方法）
     *
     * @param url      网页地址
     * @param filePath 保存文件路径
     * @return 截图文件
     */
    public static File captureScreenshotToPath(String url, String filePath) {
        return captureScreenshotToPath(url, false, filePath);
    }

    /**
     * 生成网页截图并保存到指定路径（直接使用Playwright的saveScreenshot方法）
     *
     * @param url      网页地址
     * @param fullPage 是否截取整页
     * @param filePath 保存文件路径
     * @return 截图文件
     */
    public static File captureScreenshotToPath(String url, boolean fullPage, String filePath) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(true)
            );
            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions()
                            .setViewportSize(1920, 1080)
            );
            Page page = context.newPage();
            page.setDefaultTimeout(DEFAULT_TIMEOUT);

            page.navigate(url);
            page.waitForLoadState(LoadState.NETWORKIDLE);
            page.waitForTimeout(DEFAULT_WAIT_AFTER_LOAD);

            Path path = Path.of(filePath);
            Files.createDirectories(path.getParent());

            page.screenshot(
                    new Page.ScreenshotOptions()
                            .setPath(path)
                            .setFullPage(fullPage)
                            .setType(ScreenshotType.PNG)
            );
            return path.toFile();
        } catch (IOException e) {
            throw new RuntimeException("截图保存失败: " + filePath, e);
        }
    }
}
