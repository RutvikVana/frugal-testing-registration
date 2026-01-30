import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

/**
 * Intelligent Registration System - Automation Test Suite
 * 
 * Test Scenarios:
 * 1. Negative Test: Missing mandatory fields
 * 2. Positive Test: Successful form submission
 * 3. Logic Test: Dropdown dependency, password validation, submit button state
 * 
 * Preconditions:
 * - ChromeDriver should be configured in PATH or specify the driver path
 * - Application should be running on http://localhost:8000 or update the BASE_URL
 * - Java 11+ and Selenium 4.x should be installed
 */
public class RegistrationTest {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8000/index.html";
    
    public RegistrationTest() {
        // Set ChromeDriver path to the downloaded chromedriver
        System.setProperty("webdriver.chrome.driver", 
            "C:\\Users\\kalya\\Desktop\\PROJECTS\\Frugal_Testing_Registration_Form\\frugal-testing-registration\\automation\\chromedriver-win64\\chromedriver.exe");
        
        // Initialize ChromeDriver
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    /**
     * Test Case 1: Negative Scenario - Missing Mandatory Fields
     * Expected Result: Error messages displayed, submit button remains disabled
     */
    public void testMissingMandatoryFields() {
        System.out.println("\n=== Test Case 1: Missing Mandatory Fields ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            // Verify submit button is disabled initially
            WebElement submitBtn = driver.findElement(By.id("submitBtn"));
            assert submitBtn.getAttribute("disabled") != null : "Submit button should be disabled initially";
            System.out.println("✓ Submit button is disabled on page load");
            
            // Leave all fields empty and try to submit by clicking submit button
            ((JavascriptExecutor) driver).executeScript("document.getElementById('registrationForm').dispatchEvent(new Event('submit'));");
            Thread.sleep(1000);
            
            // Verify error summary is displayed
            WebElement errorSummary = driver.findElement(By.id("errorSummary"));
            assert errorSummary.isDisplayed() : "Error summary should be displayed";
            System.out.println("✓ Error summary displayed for missing fields");
            
            // Verify specific error messages
            WebElement firstNameError = driver.findElement(By.id("firstNameError"));
            assert !firstNameError.getText().isEmpty() : "First name error should be displayed";
            System.out.println("✓ First name error message displayed");
            
            WebElement emailError = driver.findElement(By.id("emailError"));
            assert !emailError.getText().isEmpty() : "Email error should be displayed";
            System.out.println("✓ Email error message displayed");
            
            // Verify fields are highlighted in red
            WebElement firstName = driver.findElement(By.id("firstName"));
            assert firstName.getAttribute("class").contains("error") : "First name field should have error class";
            System.out.println("✓ Invalid fields are highlighted with error styling");
            
            System.out.println("✓ Test Case 1 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 1 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 1 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test Case 2: Negative Scenario - Invalid Email Format
     * Expected Result: Email error message displayed
     */
    public void testInvalidEmailFormat() {
        System.out.println("\n=== Test Case 2: Invalid Email Format ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            WebElement emailField = driver.findElement(By.id("email"));
            emailField.clear();
            emailField.sendKeys("invalidemail");
            emailField.sendKeys(org.openqa.selenium.Keys.TAB);
            Thread.sleep(1000);
            
            // Verify error message
            WebElement emailError = driver.findElement(By.id("emailError"));
            assert emailError.isDisplayed() : "Email error should be displayed";
            assert emailError.getText().contains("valid email") : "Error message should indicate invalid email";
            System.out.println("✓ Invalid email error message displayed: " + emailError.getText());
            
            // Verify field is highlighted
            assert emailField.getAttribute("class").contains("error") : "Email field should have error class";
            System.out.println("✓ Email field is highlighted in red");
            
            System.out.println("✓ Test Case 2 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 2 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 2 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test Case 3: Negative Scenario - Disposable Email Detection
     * Expected Result: Disposable email error message displayed
     */
    public void testDisposableEmailBlocked() {
        System.out.println("\n=== Test Case 3: Disposable Email Blocked ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            WebElement emailField = driver.findElement(By.id("email"));
            emailField.clear();
            emailField.sendKeys("testuser@tempmail.com");
            emailField.sendKeys(org.openqa.selenium.Keys.TAB);
            Thread.sleep(1000);
            
            // Verify error message for disposable email
            WebElement emailError = driver.findElement(By.id("emailError"));
            assert emailError.isDisplayed() : "Email error should be displayed";
            assert emailError.getText().contains("Disposable") : "Error message should indicate disposable email";
            System.out.println("✓ Disposable email blocked: " + emailError.getText());
            
            System.out.println("✓ Test Case 3 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 3 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 3 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test Case 4: Negative Scenario - Phone Number Validation by Country
     * Expected Result: Phone number validation based on selected country
     */
    public void testPhoneNumberValidation() {
        System.out.println("\n=== Test Case 4: Phone Number Validation by Country ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            // Select US country
            Select countrySelect = new Select(driver.findElement(By.id("country")));
            countrySelect.selectByValue("US");
            Thread.sleep(1000);
            System.out.println("✓ Selected US country");
            
            // Enter invalid US phone number
            WebElement phoneField = driver.findElement(By.id("phone"));
            phoneField.clear();
            phoneField.sendKeys("12345");
            phoneField.sendKeys(org.openqa.selenium.Keys.TAB);
            Thread.sleep(1000);
            
            // Verify error message
            WebElement phoneError = driver.findElement(By.id("phoneError"));
            assert !phoneError.getText().isEmpty() : "Phone error should be displayed";
            System.out.println("✓ Invalid US phone format error: " + phoneError.getText());
            
            // Try valid US phone number
            phoneField.clear();
            phoneField.sendKeys("(555) 123-4567");
            phoneField.sendKeys(org.openqa.selenium.Keys.TAB);
            Thread.sleep(1000);
            
            // Verify no error message
            assert phoneError.getText().isEmpty() : "Phone error should not be displayed for valid number";
            System.out.println("✓ Valid US phone number accepted");
            
            System.out.println("✓ Test Case 4 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 4 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 4 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    
    public void testPasswordMismatch() {
        System.out.println("\n=== Test Case 5: Password Mismatch ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement confirmPasswordField = driver.findElement(By.id("confirmPassword"));
            
            passwordField.sendKeys("SecurePass123!");
            confirmPasswordField.sendKeys("DifferentPass123!");
            confirmPasswordField.sendKeys(org.openqa.selenium.Keys.TAB);
            Thread.sleep(1000);
            
            // Verify error message
            WebElement confirmPasswordError = driver.findElement(By.id("confirmPasswordError"));
            assert confirmPasswordError.isDisplayed() : "Confirm password error should be displayed";
            assert confirmPasswordError.getText().contains("do not match") : "Error should indicate password mismatch";
            System.out.println("✓ Password mismatch error displayed: " + confirmPasswordError.getText());
            
            System.out.println("✓ Test Case 5 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 5 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 5 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test Case 6: Logic Test - Submit Button Enable/Disable
     * Expected Result: Submit button enables only when all required fields are valid
     */
    public void testSubmitButtonEnableDisable() {
        System.out.println("\n=== Test Case 6: Submit Button Enable/Disable Logic ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            WebElement submitBtn = driver.findElement(By.id("submitBtn"));
            
            // Initially disabled
            assert submitBtn.getAttribute("disabled") != null : "Submit button should be disabled initially";
            System.out.println("✓ Submit button is disabled initially");
            
            // Fill only first name
            driver.findElement(By.id("firstName")).sendKeys("John");
            Thread.sleep(500);
            assert submitBtn.getAttribute("disabled") != null : "Submit button should remain disabled";
            System.out.println("✓ Submit button remains disabled with partial fields");
            
            // Fill all mandatory fields
            driver.findElement(By.id("lastName")).sendKeys("Doe");
            driver.findElement(By.id("email")).sendKeys("john@example.com");
            
            Select countrySelect = new Select(driver.findElement(By.id("country")));
            countrySelect.selectByValue("US");
            Thread.sleep(500);
            
            driver.findElement(By.id("phone")).sendKeys("(555) 123-4567");
            
            List<WebElement> genderRadios = driver.findElements(By.name("gender"));
            genderRadios.get(0).click();
            
            driver.findElement(By.id("password")).sendKeys("SecurePass123!");
            driver.findElement(By.id("confirmPassword")).sendKeys("SecurePass123!");
            
            driver.findElement(By.id("terms")).click();
            
            Thread.sleep(1000);
            
            // Verify submit button is now enabled
            assert submitBtn.getAttribute("disabled") == null : "Submit button should be enabled when all required fields are valid";
            System.out.println("✓ Submit button is enabled when all required fields are filled");
            
            System.out.println("✓ Test Case 6 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 6 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 6 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test Case 7: Positive Scenario - Successful Form Submission
     * Expected Result: Success message displayed, form resets
     */
    public void testSuccessfulFormSubmission() {
        System.out.println("\n=== Test Case 7: Successful Form Submission ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            // Fill all form fields
            driver.findElement(By.id("firstName")).sendKeys("John");
            driver.findElement(By.id("lastName")).sendKeys("Doe");
            driver.findElement(By.id("email")).sendKeys("john.doe@gmail.com");
            
            Select countrySelect = new Select(driver.findElement(By.id("country")));
            countrySelect.selectByValue("US");
            Thread.sleep(500);
            
            driver.findElement(By.id("phone")).sendKeys("(555) 123-4567");
            driver.findElement(By.id("age")).sendKeys("30");
            
            List<WebElement> genderRadios = driver.findElements(By.name("gender"));
            genderRadios.get(0).click();
            
            driver.findElement(By.id("address")).sendKeys("123 Main Street, Springfield");
            
            // Select state and city
            Select stateSelect = new Select(driver.findElement(By.id("state")));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='state']/option[2]")));
            stateSelect.selectByIndex(1);
            Thread.sleep(500);
            
            Select citySelect = new Select(driver.findElement(By.id("city")));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='city']/option[2]")));
            citySelect.selectByIndex(1);
            Thread.sleep(500);
            
            driver.findElement(By.id("password")).sendKeys("SecurePass123!");
            driver.findElement(By.id("confirmPassword")).sendKeys("SecurePass123!");
            
            driver.findElement(By.id("terms")).click();
            
            Thread.sleep(1000);
            
            // Verify submit button is enabled
            WebElement submitBtn = driver.findElement(By.id("submitBtn"));
            assert submitBtn.getAttribute("disabled") == null : "Submit button should be enabled";
            System.out.println("✓ Submit button is enabled");
            
            // Submit form
            submitBtn.click();
            Thread.sleep(2000);
            
            // Verify success message
            WebElement successMessage = driver.findElement(By.id("successMessage"));
            assert successMessage.isDisplayed() : "Success message should be displayed";
            assert successMessage.getText().contains("successful") : "Success message should indicate successful registration";
            System.out.println("✓ Success message displayed: " + successMessage.getText());
            
            Thread.sleep(2000);
            
            // Verify form is reset
            WebElement firstNameAfterReset = driver.findElement(By.id("firstName"));
            assert firstNameAfterReset.getAttribute("value").isEmpty() : "Form should be reset after submission";
            System.out.println("✓ Form has been reset after successful submission");
            
            System.out.println("✓ Test Case 7 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 7 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 7 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test Case 8: Logic Test - Dropdown Dependency (State & City)
     * Expected Result: State and City dropdowns populate based on selected country
     */
    public void testDropdownDependency() {
        System.out.println("\n=== Test Case 8: Dropdown Dependency (Country -> State -> City) ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            // Select country
            Select countrySelect = new Select(driver.findElement(By.id("country")));
            countrySelect.selectByValue("US");
            Thread.sleep(1000);
            
            // Verify states are populated
            Select stateSelect = new Select(driver.findElement(By.id("state")));
            List<WebElement> stateOptions = stateSelect.getOptions();
            assert stateOptions.size() > 1 : "State dropdown should be populated after country selection";
            System.out.println("✓ States populated for selected country: " + stateOptions.size() + " options");
            
            // Select state
            stateSelect.selectByIndex(1);
            Thread.sleep(1000);
            
            // Verify cities are populated
            Select citySelect = new Select(driver.findElement(By.id("city")));
            List<WebElement> cityOptions = citySelect.getOptions();
            assert cityOptions.size() > 1 : "City dropdown should be populated after state selection";
            System.out.println("✓ Cities populated for selected state: " + cityOptions.size() + " options");
            
            System.out.println("✓ Test Case 8 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 8 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 8 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test Case 9: Logic Test - Password Strength Meter
     * Expected Result: Password strength indicator updates based on password input
     */
    public void testPasswordStrengthMeter() {
        System.out.println("\n=== Test Case 9: Password Strength Meter ===");
        try {
            driver.navigate().to(BASE_URL);
            Thread.sleep(2000);
            
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement strengthMeter = driver.findElement(By.id("strengthMeter"));
            WebElement strengthText = driver.findElement(By.id("strengthText"));
            
            // Weak password
            passwordField.clear();
            passwordField.sendKeys("weak");
            Thread.sleep(500);
            assert strengthMeter.getAttribute("class").contains("weak") : "Meter should indicate weak password";
            assert strengthText.getText().toLowerCase().contains("weak") : "Text should indicate weak password";
            System.out.println("✓ Weak password detected: " + strengthText.getText());
            
            // Medium password
            passwordField.clear();
            passwordField.sendKeys("MediumPass123");
            Thread.sleep(500);
            assert strengthMeter.getAttribute("class").contains("medium") : "Meter should indicate medium password";
            assert strengthText.getText().toLowerCase().contains("medium") : "Text should indicate medium password";
            System.out.println("✓ Medium password detected: " + strengthText.getText());
            
            // Strong password
            passwordField.clear();
            passwordField.sendKeys("StrongPass123!@#");
            Thread.sleep(500);
            assert strengthMeter.getAttribute("class").contains("strong") : "Meter should indicate strong password";
            assert strengthText.getText().toLowerCase().contains("strong") : "Text should indicate strong password";
            System.out.println("✓ Strong password detected: " + strengthText.getText());
            
            System.out.println("✓ Test Case 9 PASSED\n");
            
        } catch (AssertionError e) {
            System.out.println("✗ Test Case 9 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Test Case 9 ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Run all test cases
     */
    public void runAllTests() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("INTELLIGENT REGISTRATION SYSTEM - AUTOMATION TEST SUITE");
        System.out.println("=".repeat(70));
        
        testMissingMandatoryFields();
        testInvalidEmailFormat();
        testDisposableEmailBlocked();
        testPhoneNumberValidation();
        testPasswordMismatch();
        testSubmitButtonEnableDisable();
        testSuccessfulFormSubmission();
        testDropdownDependency();
        testPasswordStrengthMeter();
        
        System.out.println("=".repeat(70));
        System.out.println("TEST SUITE COMPLETED");
        System.out.println("=".repeat(70) + "\n");
    }
    
    /**
     * Cleanup - close browser
     */
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }
    
    /**
     * Main method to execute tests
     */
    public static void main(String[] args) {
        RegistrationTest test = null;
        try {
            test = new RegistrationTest();
            test.runAllTests();
        } finally {
            if (test != null) {
                test.tearDown();
            }
        }
    }
}
