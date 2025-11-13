import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class Redio_Checkbox_Example
{
    WebDriver driver;

    @BeforeMethod
    public void redio_checkbox_beforeTest()
    {
        driver =new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void redioTest()
    {
        //-------Redio------
        // 01 Find the default select radio button
        driver.get("https://www.leafground.com/radio.xhtml");

        boolean chromeredioOption =  driver.findElement(By.id("j_idt87:console2:0")).isSelected();
        boolean firefoxredioOption =  driver.findElement(By.id("j_idt87:console2:1")).isSelected();
        boolean safariredioOption =  driver.findElement(By.id("j_idt87:console2:2")).isSelected();
        boolean edgeredioOption =  driver.findElement(By.id("j_idt87:console2:3")).isSelected();

        if (chromeredioOption)
        {
            String ChromeText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:0']")).getText();
            System.out.println("Default select redio button is :" + ChromeText);

        } else if (firefoxredioOption)
        {
            String FirefoxText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:1']")).getText();
            System.out.println("Default select redio button is :" + FirefoxText);

        } else if (safariredioOption)
        {
            String safariText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:2']")).getText();
            System.out.println("Default select redio button is :" + safariText);

        } else if (edgeredioOption)
        {
            String edgeText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:3']")).getText();
            System.out.println("Default select redio button is :" + edgeText);

        }

        // 02 Select the age group (only if not selected)
        WebElement myAgeGroup = driver.findElement(By.id("j_idt87:age:0"));
        boolean isChecked = myAgeGroup.isSelected();
        if (!isChecked)
        {
            driver.findElement(By.xpath("//label[@for='j_idt87:age:0']")).click();
        }

    }

    @Test
    public void CheckboxTest()
    {
        driver.get("https://www.leafground.com/checkbox.xhtml");

        List<WebElement> checkBoxList =  driver.findElements(By.xpath("//table[@id='j_idt87:basic']//label"));
        for (WebElement element : checkBoxList)
        {
           if (!(element.getText().equals("Others")))
           {
               element.click();
           }
        }

        for (int i=1; i<=checkBoxList.size(); i++)
        {
            boolean checkBoxstatus = driver.findElement(By.xpath("(//table[@id='j_idt87:basic']//input)[" + i + "]")).isSelected();
            System.out.println("Checkbox " + i + " selected status is :" + checkBoxstatus );

        }
    }
}
