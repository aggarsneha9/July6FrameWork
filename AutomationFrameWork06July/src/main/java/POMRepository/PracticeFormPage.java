package POMRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLibrary.BASEClass;

public class PracticeFormPage extends BASEClass { 
	
	public PracticeFormPage (WebDriver driver) {
		this.driver =driver;
        PageFactory.initElements(driver,this);
		
	}

	 @FindBy(xpath="//button[@data-target=\"#elements\"]")
	 private WebElement elementsTab;
	 
	 @FindBy(xpath="//button[@data-target=\"#alerts\"]")
	 private WebElement alertsTab;
	 
	 @FindBy(xpath="//button[@data-target=\"#Widget\"]")
	 private WebElement WidegetsTab;
	 
	 @FindBy(xpath="//button[@data-target=\"#interations\"]")
	 private WebElement interactionTab;
	 
	 
	 
//	 public void clickOnElementsTab() {
//		 clickOnEle(elementsTab);
//		  }
//	 
//	 public void clickOnalertsTab() {
//		 clickOnEle(alertsTab);
//			 
//		 }
//		
//		 
//	 public void clickOnWidgetsTab() {
//		 clickOnEle(WidegetsTab);
//		 
//	 }
//	 
//	 
//	 public void clickONinteractionTab() {
//		 clickOnEle(interactionTab);
//		 
//	 }
//	 
//
//}
