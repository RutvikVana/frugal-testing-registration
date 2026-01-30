# Intelligent Registration System

A modern, responsive registration form with comprehensive client-side validation and automated testing using Selenium WebDriver.

## Project Overview

This project implements a complete registration system with:
- **Responsive HTML/CSS/JavaScript form** with 13 fields
- **Client-side validations** (10+ validation rules)
- **Smart features**: Password strength meter, cascading dropdowns, disposable email blocking, country-specific phone validation
- **Automated testing** with Selenium WebDriver (9 test cases)
- **Professional UI** with real-time feedback and error handling

## Features

### Form Fields (13 Total)
- First Name (Required)
- Last Name (Required)
- Email (Required) - with disposable email blocking
- Phone Number (Required) - country-specific validation
- Age (Optional)
- Gender (Required) - Radio buttons (Male, Female, Other)
- Address (Optional)
- Country (Required) - Dropdown with cascading states
- State (Optional) - Cascading dropdown
- City (Optional) - Cascading dropdown
- Password (Required) - with strength meter
- Confirm Password (Required)
- Terms & Conditions (Required) - Checkbox

### Validation Rules
✅ Real-time validation with inline error messages  
✅ Red highlighting for invalid fields  
✅ Email format validation  
✅ Disposable email domain blocking (10+ domains)  
✅ Country-specific phone number validation (US, UK, India, Canada, Australia)  
✅ Password strength meter (Weak/Medium/Strong)  
✅ Password confirmation matching  
✅ Terms & Conditions checkbox requirement  
✅ Submit button disabled until all required fields are valid  
✅ Success message on form submission with auto-reset  

### Automation Testing
- **9 comprehensive test cases** covering:
  - Negative scenarios (missing fields, invalid data)
  - Positive scenario (successful submission)
  - Form logic validation (dropdowns, password strength, button states)

## Project Structure

```
frugal-testing-registration/
├── registration-form/
│   ├── index.html          # Form structure
│   ├── style.css           # Responsive styling
│   └── script.js           # Validation & interactivity
├── automation/
│   ├── RegistrationTest.java     # Selenium test suite
│   ├── lib/                       # Selenium dependencies
│   ├── chromedriver-win64/        # ChromeDriver executable
│   └── screenshots/               # Test result screenshots
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites
- **For Web Form**: Any modern web browser
- **For Automation Tests**: 
  - Java 22+
  - Selenium WebDriver 4.15.0
  - ChromeDriver 145.0.7632.26 (matching your Chrome browser version)

### Running the Form

1. Navigate to the project directory:
```bash
cd frugal-testing-registration/registration-form
```

2. Start the local HTTP server:
```bash
python -m http.server 8000
```

3. Open your browser and go to:
```
http://localhost:8000
```

### Running Automated Tests

1. Navigate to automation folder:
```bash
cd frugal-testing-registration/automation
```

2. Compile the test file:
```bash
javac -cp "selenium-api-4.15.0.jar;selenium-chrome-driver-4.15.0.jar;selenium-chromium-driver-4.15.0.jar;selenium-remote-driver-4.15.0.jar;selenium-support-4.15.0.jar;selenium-http-4.15.0.jar;selenium-manager-4.15.0.jar;selenium-json-4.15.0.jar;lib/*;." RegistrationTest.java
```

3. Run the tests:
```bash
java -cp "selenium-api-4.15.0.jar;selenium-chrome-driver-4.15.0.jar;selenium-chromium-driver-4.15.0.jar;selenium-remote-driver-4.15.0.jar;selenium-support-4.15.0.jar;selenium-http-4.15.0.jar;selenium-manager-4.15.0.jar;selenium-json-4.15.0.jar;lib/*;." RegistrationTest
```

## Form Validation Examples

### Disposable Email Domains Blocked
- tempmail.com
- throwaway.email
- 10minutemail.com
- guerrillamail.com
- mailinator.com
- And 5+ more...

### Country-Specific Phone Formats
- **US**: (XXX) XXX-XXXX
- **UK**: XXXX XXXX XXX
- **India**: XXXXX XXXXX
- **Canada**: (XXX) XXX-XXXX
- **Australia**: XX XXXX XXXX

### Password Strength Levels
- 🔴 **Weak**: Less than 8 characters or no special characters
- 🟡 **Medium**: 8+ characters with uppercase or numbers
- 🟢 **Strong**: 8+ characters with uppercase, numbers, AND special characters

## Test Scenarios

### Negative Test Cases
1. Missing mandatory fields → Error messages displayed
2. Invalid email format → Email error shown
3. Disposable email domain → Specific error message
4. Invalid phone format → Phone validation error
5. Password mismatch → Confirm password error

### Positive Test Case
- All fields filled with valid data → Form submits successfully with success message

### Logic Test Cases
1. Country selection → State dropdown auto-populates
2. State selection → City dropdown auto-populates
3. Password strength → Meter updates in real-time
4. Submit button → Disabled initially, enabled when all required fields are valid

## Browser Compatibility

- ✅ Chrome/Chromium
- ✅ Firefox
- ✅ Safari
- ✅ Edge
- ✅ Responsive on mobile devices

## Technologies Used

- **Frontend**: HTML5, CSS3, JavaScript (ES6+)
- **Testing**: Selenium WebDriver 4.15.0
- **Language**: Java 22
- **Build Tool**: Maven-compatible JAR structure
- **Server**: Python HTTP Server (for local testing)

## Key Features Implemented

✅ Responsive grid layout (mobile-first design)  
✅ Gradient background with animations  
✅ Real-time form validation on blur and input  
✅ Dynamic error summary at the top of the form  
✅ Inline field-level error messages  
✅ Password strength visual indicator  
✅ Cascading dropdown menus  
✅ Form reset on successful submission  
✅ Success message display (auto-dismissible)  
✅ Submit button state management  

## Accessibility Features

- Semantic HTML with proper labels
- ARIA-compatible form structure
- Keyboard navigation support
- Clear error messages for screen readers
- Proper color contrast for error states

## Future Enhancements

- Backend API integration for form submission
- Email verification
- Two-factor authentication
- Advanced password security (hashing, salting)
- Database integration
- User profile management

## Course Requirements Met

✅ Registration form with 13 fields  
✅ Client-side validations (10+ rules)  
✅ Error messages inline and summary  
✅ Submit button state management  
✅ Automation test suite (9 test cases)  
✅ Error state screenshot (error-state.png)  
✅ Success state screenshot (success-state.png)  
✅ Complete documentation  

## Contact & Support

For issues or questions, please refer to the project documentation or contact the development team.

## License

This project is created for educational purposes as part of the Frugal Testing Software Engineer course.

---

**Last Updated**: January 30, 2026  
**Version**: 1.0.0
