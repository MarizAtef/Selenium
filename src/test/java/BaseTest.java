import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class BaseTest {

    private static WebDriver  driver; //global field of webdriver
    private static final By input =By.linkText("Inputs");
    private static final By inputUpdate =By.xpath("//a[contains(text(), 'Inputs')]");
    public static void main(String[] args) {
        driver =new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");// navigate to the url -> opens the url in the browser
        //driver.manage().window().fullscreen();//full screen the browser window (f11)
        driver.manage().window().maximize();// maxmixe the browser window
        //driver.manage().window().setSize(new Dimension(338,544)); //set the size of the browser window

       String title=  driver.getTitle(); //read title of the page
       System.out.println(title);
       // WebElement titleText = driver.findElement(By.className("heading"));
        //System.out.println(titleText.getText());

        //locate element
        //driver.findElement(By.tagName("a")); //returns the first element with the tag name 'a'
        //WebElement inputlocatorlink= driver.findElement(input); //returns the first element with the link text
      //  WebElement inputlocator= driver.findElement(inputUpdate); //returns the first element with the link text
      //  inputlocator.click();

        //getInput(27).click();
//        WebElement i =getInput(27);
//        if(i.equals(inputlocatorlink))
//        {
//            i.click();
//            System.out.println(i);
//        }
//        else
//        {
//            System.out.println("wrong");
//        }
        //
        //  driver.findElements(By.tagName("a"));
//      List<WebElement> links= driver.findElements(By.tagName("a"));
//           System.out.println("size :"+ links.size());
       // -----------------------------------------------------------------------------------------
//session 2
        driver.findElement(input).click();;
        driver.findElement(By.cssSelector("#content > div > div > div > input[type=number]")).sendKeys("1");



        //   driver.close(); //close the browser without terminate the session
      //  driver.quit(); //close the browser and terminate the session
    }
    //dynamic locator
    public static WebElement getInput(int i)
    {
        return driver.findElement(By.xpath("//ul/li[" + i + "]//a"));
    }
}
