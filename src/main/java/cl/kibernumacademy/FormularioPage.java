package cl.kibernumacademy;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FormularioPage {
    private WebDriver driver;
    // Personal Information
    private By textFirstName = By.id("firstName");
    private By textLastName = By.id("lastName");
    private By textEmail = By.id("userEmail");
    private By textUserNumber = By.id("userNumber");
    // Gender
    private By selectRadioGenderMale = By.id("gender-radio-1");
    private By selectRadioGenderFemale = By.xpath("//label[text()='Female']");
    private By selectRadioGenderOther = By.id("gender-radio-3");
    // Hobbies
    private By checkHobbieReading = By.xpath("//label[text()='Reading']");
    private By checkHobbieMusic = By.xpath("//label[text()='Music']");
    // State and City
    private By selectState = By.id("state");
    private By selectStateNCR = By.xpath("//div[text()='NCR']");
    private By selectStateDelhi = By.xpath("//div[text()='Delhi']");
    // Current Address
    private By textCurrentAddress = By.id("currentAddress");
    // Submit Button
    private By buttonSubmit = By.id("submit");

    public FormularioPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getFirstName() {
        return driver.findElement(textFirstName).getAttribute("value");
    }

    public String getLastName() {
        return driver.findElement(textLastName).getAttribute("value");
    }

    public String getEmail() {
        return driver.findElement(textEmail).getAttribute("value");
    }

    public void setFirstName(String name) {
        driver.findElement(textFirstName).clear();
        driver.findElement(textFirstName).sendKeys(name);
    }

    public void setLastName(String lastName) {
        driver.findElement(textLastName).clear();
        driver.findElement(textLastName).sendKeys(lastName);
    }

    public void setUserEmail(String email) {
        driver.findElement(textEmail).clear();
        driver.findElement(textEmail).sendKeys(email);
    }

    public void setUserNumber(String mobile) {
        driver.findElement(textUserNumber).clear();
        driver.findElement(textUserNumber).sendKeys(mobile);
    }

    public void setAddress(String address) {
        driver.findElement(textCurrentAddress).clear();
        driver.findElement(textCurrentAddress).sendKeys(address);
    }

    public void selectGender(String gender) {
        WebElement radio = null;
        switch (gender.toLowerCase()) {
            case "masculino":
                driver.findElement(selectRadioGenderMale).click();
                ;
                break;
            case "femenino":
                driver.findElement(selectRadioGenderFemale).click();
                ;
                break;
            case "otro":
                driver.findElement(selectRadioGenderOther).click();
                ;
                break;
            default:
                System.out.println("Opción no válida");
                break;
        }
        if (radio != null) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", radio);
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -80)");
            radio.click();
        }

    }

    // Selecciona los checkbox de Music y Reading
    public void selectHobby(String hobby) {

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(checkHobbieReading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(checkHobbieMusic));

        switch (hobby.toLowerCase()) {
            case "lectura":
                driver.findElement(checkHobbieReading).click();
                break;
            case "música":
                driver.findElement(checkHobbieMusic).click();
                break;
            default:
                System.out.println("Opción no válida");
                break;
        }

    }

    // Selecciona de la lista STATE NCR y de la lista de CITY Delhi
    public void selectStateAndCity(String state, String city) {
        driver.findElement(By.id("state")).click();
        driver.findElement(selectStateNCR).click();
        driver.findElement(By.id("city")).click();
        driver.findElement(selectStateDelhi).click();
    }

    // Clickea el boton SUBMIT para validar los campos de formulario
    public void clickSubmitButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(buttonSubmit));
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -80)");
        driver.findElement(buttonSubmit).click();
    }
}
