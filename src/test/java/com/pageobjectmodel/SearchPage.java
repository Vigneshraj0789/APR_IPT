package com.pageobjectmodel;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.SearchPageInterFaceElement;

public class SearchPage extends Base_Class implements SearchPageInterFaceElement {

	@FindBy(xpath = men_xpath)
	private WebElement men;
	
	@FindBy(linkText = jackets_linkText)
	private WebElement jackets;
	
	@FindBy(xpath = montana_xpath)
	private WebElement montana;
	
	@FindBy(xpath = size_xpath)
	private WebElement size;
	
	@FindBy(xpath = colour_xpath)
	private WebElement colour;
	
	@FindBy(xpath = addToCart_xpath)
	private WebElement addToCart;
	
	public SearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void searchProduct() {
		clickOnElement(men);
		clickOnElement(jackets);
		clickOnElement(montana);
		clickOnElement(size);
		clickOnElement(colour);
		clickOnElement(addToCart);
	}
	
}
