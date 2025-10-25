import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class launchbrowser3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://docs.google.com/forms/d/e/1FAIpQLSdUCd3UWQ3VOgeg0ZzNeT-xzNawU8AJ7Xidml-w1vhfBcvBWQ/viewform?pli=1");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement name= driver.findElement(By.xpath("//input[@aria-labelledby=\"i1 i4\"]"));
		name.sendKeys("Swikriti Mondal");
		WebElement number = driver.findElement(By.xpath("//input[@aria-labelledby=\"i6 i9\"]"));
		number.sendKeys("6296742857");
		WebElement email = driver.findElement(By.xpath("//input[@aria-labelledby=\"i11 i14\"]"));
		email.sendKeys("swikritimondal04@gmail.com");
		WebElement address = driver.findElement(By.xpath("//textarea[@aria-labelledby=\"i16 i19\"]"));
		address.sendKeys("Durgapur, West Bengal");
		WebElement pin = driver.findElement(By.xpath("//input[@aria-labelledby=\"i21 i24\"]"));
		pin.sendKeys("713213");
		WebElement dob = driver.findElement(By.xpath("//input[@aria-labelledby=\"i31\"]"));
		dob.sendKeys("04052003");
		WebElement gender = driver.findElement(By.xpath("//input[@aria-labelledby=\"i32 i35\"]"));
		gender.sendKeys("Female");
		WebElement code = driver.findElement(By.xpath("//input[@aria-labelledby=\"i37 i40\"]"));
		code.sendKeys("GNFPYC");
		driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div/div[3]/div[1]/div[1]/div/span/span")).click();
		
	}

}
