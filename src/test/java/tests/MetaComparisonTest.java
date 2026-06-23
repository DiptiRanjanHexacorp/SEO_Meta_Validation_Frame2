package tests;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import models.ComparisonResult;
import models.MetaData;
import models.UrlPair;
import pages.MetaDataExtractor;
import utils.ExcelReader;
import utils.ExcelReportGenerator;

public class MetaComparisonTest {

    private WebDriver driver;
    private MetaDataExtractor extractor;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        extractor = new MetaDataExtractor(driver);
    }

    @Test
    public void compareAllPages() throws Exception {

        List<UrlPair> urls = ExcelReader.getUrlPairs();

        List<ComparisonResult> results = new ArrayList<>();

        for (UrlPair urlPair : urls) {

            System.out.println("Processing: " + urlPair.getPageName());

            MetaData stagingData =
                    extractor.extract(urlPair.getStagingUrl());

            MetaData productionData =
                    extractor.extract(urlPair.getProductionUrl());

            ComparisonResult result =
                    new ComparisonResult(
                            urlPair.getPageName(),
                            urlPair.getStagingUrl(),
                            urlPair.getProductionUrl(),
                            stagingData,
                            productionData);

            results.add(result);
        }

        ExcelReportGenerator.generateReport(results);
        
    }
    

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}