import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class buttonExample
{
    WebDriver driver;

    @BeforeMethod
    public void Pressbutton()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/button.xhtml");

    }

    @Test
    public void buttonTests()
    {
        // 01 Click and Confirm title.
        WebElement button = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt90']"));
        button.click();
        String expectedtitle = "Dashboard";
        String actualtitle = driver.getTitle();
        if (expectedtitle.equals(actualtitle))
        {
            System.out.println("Acual Title Same as Expected");
        }else
        {
            System.out.println("Acual Title Different as Expected");
        }

        //02 Find the position of the Submit button
        driver.navigate().back();
        WebElement findbutton = driver.findElement(By.id("j_idt88:j_idt94"));
        Point xyfind = findbutton.getLocation();
        int x = xyfind.getX();
        int y = xyfind.getY();
        System.out.println("X Position is : " + x + " Y Position is : " + y);

        // 03 Find the Save button color
        WebElement buttoncolour = driver.findElement(By.id("j_idt88:j_idt96"));
        String colour = buttoncolour.getCssValue("background-color");
        System.out.println("Button colour is :" + colour);

        // 04 Find the height and width of this button
        WebElement buttonsize = driver.findElement(By.id("j_idt88:j_idt98"));
        int hight = buttonsize.getSize().getHeight();
        int width = buttonsize.getSize().getWidth();
        System.out.println("Button Hight is :"+ hight + " Button Width is : " + width);




    }
}
