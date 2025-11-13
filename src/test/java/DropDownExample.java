import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class DropDownExample
{
    WebDriver driver;

    @BeforeMethod
    public void DropDownTestPage()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();


    }

    @Test
    public void leafgroundpageDropDownTest()
    {
        // 1.1 way of select value in Basic dropdown
        driver.get("https://www.leafground.com/select.xhtml");
        WebElement dropdown = driver.findElement(By.xpath("//select[@class='ui-selectonemenu']"));
        Select select = new Select(dropdown);
        select.selectByIndex(1);
        select.selectByVisibleText("Playwright");

        // 1.2 Get the number of dropdown option
        List<WebElement> listOfOptions =  select.getOptions();
        int size = listOfOptions.size();
        System.out.println("Number of element in dropdown :" + size);

        for (WebElement element:listOfOptions)
        {
            System.out.println(element.getText());
        }

        // 1.3 Using sendkeys select dropdown value
        dropdown.sendKeys("Puppeteer");

        // 1.4 Selecting value in a Bootstrap dropdown
        WebElement dropdown2 = driver.findElement(By.xpath("//div[@id='j_idt87:country']"));
        dropdown2.click();
        List<WebElement> listofdropdown2value = driver.findElements(By.xpath("//ul[@id='j_idt87:country_items']/li"));
        for (WebElement element : listofdropdown2value)
        {
            String dopDownvalue = element.getText();
            if (dopDownvalue.equals("USA"))
            {
                element.click();
                break;
            }
        }
    }

    // 02 Google Search - Pick avalue from suggesstion

    @Test
    public void googleSearchDropDown() throws InterruptedException {
        driver.get("https://www.google.com/");
        driver.findElement(By.name("q")).sendKeys("Palitha");
        Thread.sleep(2000);
        List<WebElement> googlrsearchList = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@class='wM6W7d']"));
        System.out.println(googlrsearchList.size());
        for (WebElement element : googlrsearchList)
        {
            System.out.println(element.getText());
        }
    }
}

