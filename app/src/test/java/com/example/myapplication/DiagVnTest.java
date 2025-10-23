package com.example.myapplication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
import java.util.Set;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.opentelemetry.sdk.trace.data.ExceptionEventData;

public class DiagVnTest {
    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeTest
    public void setup() throws Exception{

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setPlatformName("16");

//        Mở chrome
        options.setAppPackage("com.android.chrome");
        options.setAppActivity("com.google.android.apps.chrome.Main");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//        Viết hàm vào chrome app và mở web diag.vn
//        Step 1: handle page welcome chrome
//    xpath theo selenium: //android.widget.Button[contains(@text,'Use without an account')]

        WebElement buttonWithoutAccount = driver.findElement(
                By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/signin_fre_dismiss_button\"]")
        );
                if (buttonWithoutAccount != null && buttonWithoutAccount.isDisplayed()){
                    System.out.println("Đã tìm thấy nút Use without an account");
                    buttonWithoutAccount.click();
                    System.out.println("Đã click nút Use without an account");
                    Thread.sleep(3000);

                }
//                Step 2: handle next page
        WebElement buttonGotIt = driver.findElement(
                By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/ack_button\"]")
        );
                if (buttonGotIt != null && buttonGotIt.isDisplayed()){
                    System.out.println("Đã tìm thấy nút Got it");
                    buttonGotIt.click();
                    System.out.println("Đã click vào button Got it");
                    Thread.sleep(3000);
                }
//                Step 3: Nhập địa chỉ web vào ô search Chrome
        WebElement searchBox = driver.findElement(
                By.xpath("//android.widget.EditText[@resource-id=\"com.android.chrome:id/search_box_text\"]")
        );
                if (searchBox != null && searchBox.isDisplayed()){
                    System.out.println("Đã tìm thấy search box chrome");
                    searchBox.click();
                    System.out.println("Đã click vào ô search");

                    WebElement urlBar = wait.until(
                            ExpectedConditions.presenceOfElementLocated(
                                    By.id("com.android.chrome:id/url_bar")
                            )
                    );
//                    urlBar.clear();
                    urlBar.sendKeys("https://diag.vn");
                    Thread.sleep(4000);
                    driver.pressKey(new KeyEvent(AndroidKey.ENTER));
                    Thread.sleep(4000);


                }
//        Set<String> contexts = driver.getContextHandles();
//        System.out.println(contexts);
//        if (contexts.contains("WEBVIEWS_chrome")|| contexts.contains("CHROMIUM")){
//            driver.context("WEBVIEW_chrome");
//        }
        Thread.sleep(4000);
    }

//    Viết testcase
    @Test
    public void testCaseExample() throws Exception{
        Assert.assertEquals(4, 2+2);



        //    Lấy thông tin URL trang web muoosn test
        String currentURL = driver.getCurrentUrl();
        System.out.println("CurrentURL la " + currentURL);
        Assert.assertEquals(currentURL, "https://diag.vn");

        String pageTitle = driver.getTitle();
        System.out.println("Tieu de trang la " + pageTitle);
        Assert.assertEquals(pageTitle, "Trung tâm xét nghiệm uy tín - Điag");
    }

    @Test
    public void testMenu() throws Exception{
//        Dismiss các popup thua
//        driver.pressKey(new KeyEvent(AndroidKey.BACK));
//        Thread.sleep(2000);
////        Chuyển sang native app
        driver.context("NATIVE_APP");
        Thread.sleep(2000);
////        Bước 1: Click vào button hambuger
       try{
            WebElement hambugerMenu = driver.findElement(
                   By.xpath("//android.widget.Button[@resource-id=\"diag-mobile-menu-button\"]"));
           hambugerMenu.click();            System.out.println("Đã tìm thấy element button hambuger");
       }catch (Exception e){
            System.out.println("Không tìm thấy element button hambuger");
        }
//       Kiểm tra menu item
        String[] menus ={
               "Xét nghiệm",
                "Phòng khám đa khoa",
                "Lấy mẫu tại nhà",
                "Tiêm chủng",
                "Bảo hiểm",
                "Khuyến mãi",
                "Về DIAG",
                "Blog"
        };
       int found = 0;
        for (String menu: menus) {
            try {
                driver.findElement(
                        By.xpath("//android.widget.TextView[@text=\"" + menu +"\"]")
                );
                found = found +1;
            } catch (Exception e) {
                System.out.println("Menu not found: " + menu);
            }
        }
        if(found == menus.length){
            System.out.println("Đã tìm thấy" + found + "menu");
            Assert.assertTrue(true);
        }else {
            Assert.fail("Không tìm thấy đầy đủ menu");
        }
//        Test click submenu
        try {
            WebElement subMenuXetNghiem = driver.findElement(
                    By.xpath("(//android.widget.Button[@text=\"\uF078\"])[1]\n")
            );
            subMenuXetNghiem.click();
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("Không tìm thấy submenu của menu Xét nghiệm");
        }
    }
    @AfterTest
    public void tearDown(){
        if (driver !=null){
            driver.quit();
        }
    }
}
