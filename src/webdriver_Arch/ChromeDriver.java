package webdriver_Arch;

public class ChromeDriver implements Webdriver {
    
	public ChromeDriver () {
		System.out.println("launch chrome browser");
	}
	
	@Override
	public void get(String url) {
		System.out.println("launch url " + url);
		
	}

	@Override
	public String getTitle() {
		return "My Title";
		
	}

	@Override
	public void findElement(String ele) {
		System.out.println("find the element: " + ele);
		
	}

	@Override
	public void click(String ele) {
		System.out.println("cicking on element : " + ele);

	}

	@Override
	public void sendKeys(String ele, String value) {
		System.out.println("entering the value in ele: " + ele + " value == " + value);

	}

	@Override
	public void quit() {
		System.out.println("close browser");

	}

}
