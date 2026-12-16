package kishmereshkin;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;
import java.util.Collections;

public class Connect {
    public  static ErrorWindowClass errorWindowClass = new ErrorWindowClass();
    public static Document connect(String src){

//        try {
//            System.out.println(src);
//            Document document =  Jsoup.connect(src)
//                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36" +
//                            " (KHTML, like Gecko) Chrome/92.0.4515.159 Safari/537.36")
//                    .timeout(10000)
//                    .maxBodySize(0).get();
//            return document;
//        } catch (IOException e) {
//            e.getMessage();
//            System.out.println("Ошибка в получении/отправке");
//            errorWindowClass.showErrorAlert("Ошибка подключения","Нет соединения с интернетом","Проверьте соединение с интернетом");
//        }
//
//
//        return null;
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            BrowserContext browserContext = browser.newContext(new Browser.NewContextOptions().setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Safari/537.36").setLocale("ru-RU").setPermissions(Collections.singletonList("geolocation"))
            );
            Page page = browserContext.newPage();

            page.navigate(src, new Page.NavigateOptions()
                    .setWaitUntil(WaitUntilState.NETWORKIDLE)
                    .setTimeout(30000));

            String htmlContext = page.content();
            browser.close();

            return Jsoup.parse(htmlContext);
        }
        catch (Exception e){
            e.printStackTrace( );
            errorWindowClass.showErrorAlert("Ошибка подключения","Нет соединения с интернетом","Проверьте соединение с интернетом");
        }
        return null;
    }
    public static Document connectNumHoroscop(String src) {//Отправка на сайт по гороскопу по номеру рождения
//        try {
//            Document document = Jsoup.connect(src)
//                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/92.0.4515.159 Safari/537.36")
//                    .timeout(10000).maxBodySize(0).get();
//            return document;
//        }catch (Exception e){
//            e.getMessage();
//            errorWindowClass.showErrorAlert("Ошибка подключения","Нет соединения с интернетом","Проверьте соединение с интернетом");
//        }
//        return null;
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            BrowserContext browserContext = browser.newContext(new Browser.NewContextOptions().setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Safari/537.36").setLocale("ru-RU").setPermissions(Collections.singletonList("geolocation"))
            );
            Page page = browserContext.newPage();

            page.navigate(src, new Page.NavigateOptions()
                    .setWaitUntil(WaitUntilState.NETWORKIDLE)
                    .setTimeout(30000));

            String htmlContext = page.content();
            browser.close();

            return Jsoup.parse(htmlContext);
        }
        catch (Exception e){
            e.printStackTrace();
            errorWindowClass.showErrorAlert("Ошибка подключения","Нет соединения с интернетом","Проверьте соединение с интернетом");
        }
        return null;
    }

}
