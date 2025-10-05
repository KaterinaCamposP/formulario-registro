package cl.kibernumacademy;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class FormularioTest {

    private WebDriver driver;
    private FormularioPage webFormularioPage;
    private final String URL = "https://demoqa.com/automation-practice-form";

    @BeforeAll
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(URL);
        webFormularioPage = new FormularioPage(driver);
    }

    @AfterAll
    void tearDown() {
        if (driver != null) {
            driver.quit(); // Cierra el navegador después de cada prueba
        }
    }

    @Test
    void testInputFirstName() {
        String inputText = "Laura";
        webFormularioPage.setFirstName(inputText);
        assertEquals(inputText, webFormularioPage.getFirstName());
    }

    @Test
    void testInputLastName() {
        String inputText = "Rodríguez";
        webFormularioPage.setLastName(inputText);
        assertEquals(inputText, webFormularioPage.getLastName());
    }

    @Test
    void testInputEmail() {
        String inputText = "laura@test.com";
        webFormularioPage.setUserEmail(inputText);
        assertEquals(inputText, webFormularioPage.getEmail());

    }

    @Test
    void testSelectRadioGenderFemale() {
        webFormularioPage.selectGender("femenino");
    }

    @Test
    public void testFormularioRegistro() {
        // Completar campos
        webFormularioPage.setFirstName("Laura");
        webFormularioPage.setLastName("Rodríguez");
        webFormularioPage.setUserEmail("laura@test.com");
        webFormularioPage.setUserNumber("987654321");
        webFormularioPage.selectGender("femenino");
        webFormularioPage.selectHobby("lectura");
        webFormularioPage.selectHobby("música");
        webFormularioPage.selectStateAndCity("NCR", "Delhi");
        webFormularioPage.setAddress("Pasaje los Colihues 370");
        webFormularioPage.clickSubmitButton();
    }
}
