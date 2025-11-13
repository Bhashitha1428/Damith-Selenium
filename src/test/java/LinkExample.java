import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class LinkExample
{
    WebDriver driver;

    @BeforeMethod
    public void OpenLinkTestPage()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/link.xhtml");
    }

    @Test
    public void LinkTests()
    {
        // 01 Take Me To DashBoard
        WebElement homelink = driver.findElement(By.linkText("Go to Dashboard"));
        homelink.click();
        driver.navigate().back();

        // 02 Find my destination
        WebElement WhereToGo = driver.findElement(By.partialLinkText("Find the URL"));
        String path =  WhereToGo.getAttribute("href");
        System.out.println("This Link is Going To : " + path);

        // 03 Am I broken link?
        WebElement broken = driver.findElement(By.linkText("Broken?"));
        broken.click();

        String title = driver.getTitle();
        if (title.contains("404")){
            System.out.println("This Link is Broken");
        }else {
            System.out.println("Not Broken");
        }
        driver.navigate().back();

        // 04 Duplicate Link
        WebElement homelink1 = driver.findElement(By.linkText("Go to Dashboard"));
        homelink1.click();
        driver.navigate().back();

        // 05 Count Links
        List<WebElement> countfullpagelinks =  driver.findElements(By.tagName("a"));
        int pagelinkcount = countfullpagelinks.size();
        System.out.println("Count Of Full Page Link : " +pagelinkcount);

        // 06 Count Layout Links
        WebElement layout = driver.findElement(By.className("layout-main-content"));
        List<WebElement> countoflayoutlink = layout.findElements(By.tagName("a"));
        System.out.println("Count Of Layout Link : " + countoflayoutlink.size());



    }

}
