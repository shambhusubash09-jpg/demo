package Frame_handling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;



public class Frame_handling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver Driver=new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		//Driver.switchTo().frame(Driver.findElement(By.id("frm1")));
		//Select dropdown=new Select(Driver.findElement(By.id("course")));
	//	dropdown.selectByVisibleText("net");
Driver.switchTo().frame(Driver.findElement(By.id("frm2")));
WebElement firstname=Driver.findElement(By.name("fName"));
firstname.sendKeys("shambhu");
WebElement lastname=Driver.findElement(By.id("lastName"));
lastname.sendKeys("subash");
WebElement gender=Driver.findElement(By.id("femalerb"));
gender.click();
WebElement language=Driver.findElement(By.id("englishchbx"));
language.click();
WebElement email=Driver.findElement(By.id("email"));
email.sendKeys("shambhusubash@gmail.com");
WebElement password=Driver.findElement(By.id("password"));
password.sendKeys("shambhu123");
WebElement register=Driver.findElement(By.id("registerbtn"));
register.click();

		}

}
