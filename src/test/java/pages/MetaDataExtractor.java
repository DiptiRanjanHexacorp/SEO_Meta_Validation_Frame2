package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import models.MetaData;

public class MetaDataExtractor 
{

private WebDriver driver;

public MetaDataExtractor(WebDriver driver) 
{
    this.driver = driver;
}

public MetaData extract(String url) 
{

    driver.get(url);

    MetaData data = new MetaData();

    data.setTitle(driver.getTitle());

    data.setMetaDescription(
            getMetaContent("description"));

    data.setRobots(
            getMetaContent("robots"));

    data.setCanonical(
            getLinkHref("canonical"));

    data.setOgTitle(
            getPropertyContent("og:title"));

    data.setOgDescription(
            getPropertyContent("og:description"));

    data.setOgUrl(
            getPropertyContent("og:url"));

    data.setOgImage(
            getPropertyContent("og:image"));

    data.setTwitterTitle(
            getMetaContent("twitter:title"));

    data.setTwitterDescription(
            getMetaContent("twitter:description"));

    data.setTwitterImage(
            getMetaContent("twitter:image"));

    try {
        data.setH1(
            driver.findElement(By.tagName("h1"))
                  .getText());
    } catch(Exception e) {
        data.setH1("NOT FOUND");
    }

    return data;
}

private String getMetaContent(String name) {

    List<WebElement> elements =
            driver.findElements(
            By.xpath("//meta[@name='" + name + "']"));

    return elements.isEmpty()
            ? "NOT FOUND"
            : elements.get(0).getAttribute("content");
}

private String getPropertyContent(String property) {

    List<WebElement> elements =
            driver.findElements(
            By.xpath("//meta[@property='" + property + "']"));

    return elements.isEmpty()
            ? "NOT FOUND"
            : elements.get(0).getAttribute("content");
}

private String getLinkHref(String rel) {

    List<WebElement> elements =
            driver.findElements(
            By.xpath("//link[@rel='" + rel + "']"));

    return elements.isEmpty()
            ? "NOT FOUND"
            : elements.get(0).getAttribute("href");
}
}
