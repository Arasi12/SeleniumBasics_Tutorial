package CollectionExample;


public class XpathTutorial {

	public static void main(String[] args) {
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver= new ChromeDriver();
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		//1. Locating element with known attribute		
		
		//*[@name='username']
		
		
		
		//2. Locating elements with known element and attribute
		
		//input[@name='username']
		
		
		
		//3. Locating elements with known visible text (exact match)
		
		//a[text()='OrangeHRM, Inc']
		
		
		
		//4. Locating elements when part of visible text is known (Partial Match)
		
		//*[contains(text(),'OrangeHRM')]
		
		
		
		
		// 5.Locating elements with Multiple Attributes
		
		//button[@type='submit'][@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']
		
		
		
		
		//6. Locating Elements when starting visible text is known
		
		//*[starts-with(text(),'Orange')]
	
		
		
		
		
		// 7. Locating elements with Dynamic Attribute Values
		
		
		//*[contains(@id,'oxd-toast')]
		//*[starts-with(@id,'oxd-toast')]
		//*[starts-with(@href,'https://www.linkedin')]
		
		
		System.out.println("---------------------------------------");
		
		
		
		// 1. Locating a Parent element
		
		//*[@class='oxd-form-row']/parent::form
		
		
		
		// 2. Child
		
		//*[@class='oxd-form-row']/child::div
		
		
		
		// 3. Ancestor
		
		//*[@class='oxd-form-row']/ancestor::div
		
		
		
		// 4. Following elements
		
		//*[@class='oxd-form-row']/following::div
		//*[@class='oxd-form-row']/following::div[last()]
		
		
	
		
		// 5. Preceding elements
		
		//*[@class='oxd-form-row']/preceding::div
		
		
		
		// 6. Following Sibling
		
		//*[@class='orangehrm-login-form']/following-sibling::*
		
		
		
		// 7. Preceding sibling
		//*[@class='orangehrm-login-form']/preceding-sibling::*
		
		
		
		System.out.println("____________________________");
	}

}
