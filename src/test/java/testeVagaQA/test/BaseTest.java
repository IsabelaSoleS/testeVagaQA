package testeVagaQA.test;

import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class BaseTest {

    public static WebDriver driver;
    public static final String URL_BASE = "https://www.automationexercise.com/login";
    public static final String CAMINHO_DRIVER = "C://Users//Saturns//Downloads//chromedriver-win64//chromedriver-win64//chromedriver-version-148.0.7778.96.exe";

public static void tirarScreenshot(String nomeArquivo) {

    try {

        File pasta = new File("target/screenshots");

        if (!pasta.exists()) {
            pasta.mkdirs();
        }

        File screenshot = ((TakesScreenshot) driver)
            .getScreenshotAs(OutputType.FILE);

        File destino = new File(
            pasta,
            nomeArquivo + ".png"
        );

        FileUtils.copyFile(screenshot, destino);

        System.out.println(
            "Screenshot salvo em: "
            + destino.getAbsolutePath()
        );

    } catch (IOException e) {

        System.out.println(
            "Erro ao salvar screenshot."
        );
        }
    }
}
