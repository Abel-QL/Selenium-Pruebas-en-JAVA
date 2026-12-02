package zd.inventario.tests.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public abstract class BaseTest {

    protected static final String BASE_URL = "http://localhost:4200";
    protected WebDriver driver;
    protected ExtentTest test;

    private static ExtentReports extent;

    static {
        new File("reports").mkdirs();
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/reporte-ejecucion.html");
        spark.config().setTheme(Theme.STANDARD);
        spark.config().setDocumentTitle("Reporte E2E - Sistema de Inventario");
        spark.config().setReportName("Suite E2E - Sistema de Gestión de Inventario");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Aplicación", "Sistema de Gestión de Inventario");
        extent.setSystemInfo("Navegador", "Google Chrome");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (extent != null) {
                extent.flush();
            }
        }));
    }

    @BeforeEach
    void setUp(TestInfo testInfo) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);

        String nombrePrueba = testInfo.getDisplayName();
        test = extent.createTest(nombrePrueba);
    }

    protected void capturarEvidencia(String paso, boolean exito) {
        try {
            String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            if (exito) {
                test.pass(paso, MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
            } else {
                test.fail(paso, MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
            }
        } catch (Exception e) {
            if (exito) {
                test.pass(paso);
            } else {
                test.fail(paso);
            }
        }
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}