package com.project.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutPage {
    private WebDriver driver;

    // Locators
    private By cartLink = By.linkText("Shopping cart");
    private By checkoutBtn = By.id("checkout");
    private By termsCheckbox = By.id("termsofservice");

    private By cardTypeDropdown = By.id("CreditCardType");
    private By cardholderName = By.id("CardholderName");
    private By cardNumber = By.id("CardNumber");
    private By expiryMonth = By.id("ExpireMonth");
    private By expiryYear = By.id("ExpireYear");
    private By cardCode = By.id("CardCode");

    private By continueBtn = By.cssSelector("button.payment-info-next-step-button");
    private By confirmBtn = By.cssSelector("button.confirm-order-next-step-button");

    private By orderSuccessMsg = By.cssSelector(".section.order-completed .title strong");
    private By paymentErrorMsg = By.cssSelector("div.message-error");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void openCart() {
        driver.findElement(cartLink).click();
    }

    public void agreeToTerms() {
        driver.findElement(termsCheckbox).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }

    public void selectCardType(String type) {
        driver.findElement(cardTypeDropdown).sendKeys(type);
    }

    public void enterCardholderName(String name) {
        driver.findElement(cardholderName).clear();
        driver.findElement(cardholderName).sendKeys(name);
    }

    public void enterCardNumber(String number) {
        driver.findElement(cardNumber).clear();
        driver.findElement(cardNumber).sendKeys(number);
    }

    public void enterExpiryMonth(String month) {
        driver.findElement(expiryMonth).sendKeys(month);
    }

    public void enterExpiryYear(String year) {
        driver.findElement(expiryYear).sendKeys(year);
    }

    public void enterCardCode(String code) {
        driver.findElement(cardCode).clear();
        driver.findElement(cardCode).sendKeys(code);
    }

    public void continuePayment() {
        driver.findElement(continueBtn).click();
    }

    public void confirmOrder() {
        driver.findElement(confirmBtn).click();
    }

    // ✅ Assertions
    public String getOrderSuccessMessage() {
        return driver.findElement(orderSuccessMsg).getText();
    }

    public String getPaymentErrorMessage() {
        return driver.findElement(paymentErrorMsg).getText();
    }

    // ✅ Expose WebElements for waits (if needed)
    public WebElement getCardNumberField() {
        return driver.findElement(cardNumber);
    }
}
