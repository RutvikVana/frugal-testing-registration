 // Disposable email domains to block
const disposableEmails = [
    'tempmail.com',
    'throwaway.email',
    '10minutemail.com',
    'guerrillamail.com',
    'mailinator.com',
    'maildrop.cc',
    'temp-mail.org',
    'trashmail.com',
    'yopmail.com',
    'fakeinbox.com'
];

// Phone number patterns by country
const phonePatterns = {
    'US': { pattern: /^(\+1)?[-.\s]?(\d{3})[-.\s]?(\d{3})[-.\s]?(\d{4})$/, length: 10, description: '(XXX) XXX-XXXX' },
    'UK': { pattern: /^(\+44)?[\s]?(\d{4}|\d{3})[\s]?(\d{3}|\d{4})[\s]?(\d{3}|\d{4})$/, length: 10, description: 'XXXX XXXX XXX' },
    'IN': { pattern: /^(\+91)?[-.\s]?(\d{5})[-.\s]?(\d{5})$/, length: 10, description: 'XXXXX XXXXX' },
    'CA': { pattern: /^(\+1)?[-.\s]?(\d{3})[-.\s]?(\d{3})[-.\s]?(\d{4})$/, length: 10, description: '(XXX) XXX-XXXX' },
    'AU': { pattern: /^(\+61)?[\s]?(\d{2})[\s]?(\d{4})[\s]?(\d{4})$/, length: 9, description: 'XX XXXX XXXX' }
};

// States by country
const statesByCountry = {
    'US': ['Alabama', 'Alaska', 'Arizona', 'Arkansas', 'California', 'Colorado', 'Connecticut', 'Delaware', 'Florida', 'Georgia'],
    'UK': ['England', 'Scotland', 'Wales', 'Northern Ireland'],
    'IN': ['Andhra Pradesh', 'Arunachal Pradesh', 'Assam', 'Bihar', 'Chhattisgarh', 'Delhi', 'Goa', 'Gujarat'],
    'CA': ['Alberta', 'British Columbia', 'Manitoba', 'New Brunswick', 'Newfoundland and Labrador'],
    'AU': ['New South Wales', 'Victoria', 'Queensland', 'South Australia', 'Western Australia', 'Tasmania']
};

// Cities by state
const citiesByState = {
    'Alabama': ['Birmingham', 'Montgomery', 'Huntsville'],
    'Alaska': ['Anchorage', 'Juneau', 'Fairbanks'],
    'Arizona': ['Phoenix', 'Tucson', 'Mesa'],
    'England': ['London', 'Manchester', 'Birmingham'],
    'Scotland': ['Edinburgh', 'Glasgow', 'Aberdeen'],
    'Wales': ['Cardiff', 'Swansea', 'Newport'],
    'Andhra Pradesh': ['Hyderabad', 'Visakhapatnam', 'Vijayawada'],
    'Arunachal Pradesh': ['Itanagar', 'Pasighat', 'Tezu'],
    'Alberta': ['Calgary', 'Edmonton', 'Lethbridge'],
    'British Columbia': ['Vancouver', 'Victoria', 'Surrey'],
    'New South Wales': ['Sydney', 'Newcastle', 'Wollongong'],
    'Victoria': ['Melbourne', 'Geelong', 'Ballarat']
};

// Form elements
const form = document.getElementById('registrationForm');
const submitBtn = document.getElementById('submitBtn');
const errorSummary = document.getElementById('errorSummary');
const errorList = document.getElementById('errorList');
const successMessage = document.getElementById('successMessage');

// Form fields
const fields = {
    firstName: document.getElementById('firstName'),
    lastName: document.getElementById('lastName'),
    email: document.getElementById('email'),
    phone: document.getElementById('phone'),
    age: document.getElementById('age'),
    gender: document.querySelectorAll('input[name="gender"]'),
    address: document.getElementById('address'),
    country: document.getElementById('country'),
    state: document.getElementById('state'),
    city: document.getElementById('city'),
    password: document.getElementById('password'),
    confirmPassword: document.getElementById('confirmPassword'),
    terms: document.getElementById('terms')
};

// Validation state
let validationState = {};

// Initialize
document.addEventListener('DOMContentLoaded', function() {
    // Add event listeners to all fields
    fields.firstName.addEventListener('blur', () => validateField('firstName'));
    fields.firstName.addEventListener('input', () => validateField('firstName'));
    
    fields.lastName.addEventListener('blur', () => validateField('lastName'));
    fields.lastName.addEventListener('input', () => validateField('lastName'));
    
    fields.email.addEventListener('blur', () => validateField('email'));
    fields.email.addEventListener('input', () => validateField('email'));
    
    fields.phone.addEventListener('blur', () => validateField('phone'));
    fields.phone.addEventListener('input', () => validateField('phone'));
    
    fields.age.addEventListener('blur', () => validateField('age'));
    fields.age.addEventListener('input', () => validateField('age'));
    
    fields.gender.forEach(radio => {
        radio.addEventListener('change', () => validateField('gender'));
    });
    
    fields.address.addEventListener('blur', () => validateField('address'));
    
    fields.country.addEventListener('change', () => {
        validateField('country');
        populateStates();
        clearStateAndCity();
    });
    
    fields.state.addEventListener('change', () => {
        validateField('state');
        populateCities();
    });
    
    fields.city.addEventListener('change', () => validateField('city'));
    
    fields.password.addEventListener('input', () => {
        validateField('password');
        validatePasswordStrength();
    });
    
    fields.confirmPassword.addEventListener('blur', () => validateField('confirmPassword'));
    fields.confirmPassword.addEventListener('input', () => validateField('confirmPassword'));
    
    fields.terms.addEventListener('change', () => validateField('terms'));
    
    // Form submission
    form.addEventListener('submit', function(e) {
        e.preventDefault();
        if (validateForm()) {
            submitForm();
        }
    });
    
    // Reset form
    form.addEventListener('reset', function() {
        resetForm();
    });
});

// Validate individual field
function validateField(fieldName) {
    let isValid = true;
    const error = document.getElementById(fieldName + 'Error');
    
    switch(fieldName) {
        case 'firstName':
            const firstName = fields.firstName.value.trim();
            if (!firstName) {
                error.textContent = 'First name is required';
                fields.firstName.classList.add('error');
                isValid = false;
            } else if (firstName.length < 2) {
                error.textContent = 'First name must be at least 2 characters';
                fields.firstName.classList.add('error');
                isValid = false;
            } else if (!/^[a-zA-Z\s]+$/.test(firstName)) {
                error.textContent = 'First name must contain only letters';
                fields.firstName.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.firstName.classList.remove('error');
            }
            break;
            
        case 'lastName':
            const lastName = fields.lastName.value.trim();
            if (!lastName) {
                error.textContent = 'Last name is required';
                fields.lastName.classList.add('error');
                isValid = false;
            } else if (lastName.length < 2) {
                error.textContent = 'Last name must be at least 2 characters';
                fields.lastName.classList.add('error');
                isValid = false;
            } else if (!/^[a-zA-Z\s]+$/.test(lastName)) {
                error.textContent = 'Last name must contain only letters';
                fields.lastName.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.lastName.classList.remove('error');
            }
            break;
            
        case 'email':
            const email = fields.email.value.trim();
            const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            
            if (!email) {
                error.textContent = 'Email is required';
                fields.email.classList.add('error');
                isValid = false;
            } else if (!emailRegex.test(email)) {
                error.textContent = 'Please enter a valid email address';
                fields.email.classList.add('error');
                isValid = false;
            } else if (isDisposableEmail(email)) {
                error.textContent = 'Disposable email domains are not allowed';
                fields.email.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.email.classList.remove('error');
            }
            break;
            
        case 'phone':
            const phone = fields.phone.value.trim();
            const country = fields.country.value;
            
            if (!phone) {
                error.textContent = 'Phone number is required';
                fields.phone.classList.add('error');
                isValid = false;
            } else if (!country) {
                error.textContent = 'Please select a country first';
                fields.phone.classList.add('error');
                isValid = false;
            } else {
                const pattern = phonePatterns[country];
                if (!pattern.pattern.test(phone)) {
                    error.textContent = `Invalid format for ${country}. Expected: ${pattern.description}`;
                    fields.phone.classList.add('error');
                    isValid = false;
                } else {
                    error.textContent = '';
                    fields.phone.classList.remove('error');
                }
            }
            break;
            
        case 'age':
            const age = fields.age.value;
            if (age && (age < 1 || age > 120 || !Number.isInteger(parseInt(age)))) {
                error.textContent = 'Please enter a valid age between 1 and 120';
                fields.age.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.age.classList.remove('error');
            }
            break;
            
        case 'gender':
            const selectedGender = Array.from(fields.gender).some(radio => radio.checked);
            if (!selectedGender) {
                error.textContent = 'Please select a gender';
                isValid = false;
            } else {
                error.textContent = '';
            }
            break;
            
        case 'address':
            const address = fields.address.value.trim();
            if (address && address.length < 5) {
                error.textContent = 'Address must be at least 5 characters if provided';
                fields.address.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.address.classList.remove('error');
            }
            break;
            
        case 'country':
            const country = fields.country.value;
            if (!country) {
                error.textContent = 'Country is required';
                fields.country.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.country.classList.remove('error');
            }
            break;
            
        case 'state':
            const state = fields.state.value;
            if (state && !state) {
                error.textContent = 'Please select a state';
                fields.state.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.state.classList.remove('error');
            }
            break;
            
        case 'city':
            const city = fields.city.value;
            if (city && !city) {
                error.textContent = 'Please select a city';
                fields.city.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.city.classList.remove('error');
            }
            break;
            
        case 'password':
            const password = fields.password.value;
            if (!password) {
                error.textContent = 'Password is required';
                fields.password.classList.add('error');
                isValid = false;
            } else if (password.length < 8) {
                error.textContent = 'Password must be at least 8 characters';
                fields.password.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.password.classList.remove('error');
            }
            break;
            
        case 'confirmPassword':
            const pwd = fields.password.value;
            const confirmPwd = fields.confirmPassword.value;
            if (!confirmPwd) {
                error.textContent = 'Please confirm your password';
                fields.confirmPassword.classList.add('error');
                isValid = false;
            } else if (pwd !== confirmPwd) {
                error.textContent = 'Passwords do not match';
                fields.confirmPassword.classList.add('error');
                isValid = false;
            } else {
                error.textContent = '';
                fields.confirmPassword.classList.remove('error');
            }
            break;
            
        case 'terms':
            if (!fields.terms.checked) {
                error.textContent = 'You must accept the terms and conditions';
                isValid = false;
            } else {
                error.textContent = '';
            }
            break;
    }
    
    validationState[fieldName] = isValid;
    updateSubmitButton();
    return isValid;
}

// Validate entire form
function validateForm() {
    const fieldsToValidate = [
        'firstName', 'lastName', 'email', 'phone', 'age',
        'gender', 'address', 'country', 'state', 'city',
        'password', 'confirmPassword', 'terms'
    ];
    
    let allValid = true;
    const errors = [];
    
    fieldsToValidate.forEach(field => {
        if (!validateField(field)) {
            allValid = false;
            errors.push(getErrorMessage(field));
        }
    });
    
    if (!allValid) {
        displayErrorSummary(errors);
    } else {
        hideErrorSummary();
    }
    
    return allValid;
}

// Get error message for display
function getErrorMessage(fieldName) {
    const labels = {
        'firstName': 'First Name',
        'lastName': 'Last Name',
        'email': 'Email',
        'phone': 'Phone Number',
        'age': 'Age',
        'gender': 'Gender',
        'address': 'Address',
        'country': 'Country',
        'state': 'State',
        'city': 'City',
        'password': 'Password',
        'confirmPassword': 'Confirm Password',
        'terms': 'Terms & Conditions'
    };
    
    const errorElement = document.getElementById(fieldName + 'Error');
    const specificError = errorElement.textContent;
    
    return `${labels[fieldName]}: ${specificError || 'This field is invalid'}`;
}

// Display error summary
function displayErrorSummary(errors) {
    errorList.innerHTML = '';
    errors.forEach(error => {
        const li = document.createElement('li');
        li.textContent = error;
        errorList.appendChild(li);
    });
    errorSummary.style.display = 'block';
    successMessage.style.display = 'none';
}

// Hide error summary
function hideErrorSummary() {
    errorSummary.style.display = 'none';
}

// Update submit button state
function updateSubmitButton() {
    const requiredFields = ['firstName', 'lastName', 'email', 'phone', 'gender', 'country', 'password', 'confirmPassword', 'terms'];
    
    // Check if all required fields have been validated and are valid
    const allFieldsChecked = requiredFields.every(field => validationState.hasOwnProperty(field));
    const allValid = allFieldsChecked && requiredFields.every(field => validationState[field] === true);
    
    // Only enable button if ALL required fields are filled with valid data
    submitBtn.disabled = !allValid;
}

// Validate password strength
function validatePasswordStrength() {
    const password = fields.password.value;
    const strengthMeter = document.getElementById('strengthMeter');
    const strengthText = document.getElementById('strengthText');
    
    let strength = 0;
    
    if (password.length >= 8) strength++;
    if (password.length >= 12) strength++;
    if (/[a-z]/.test(password) && /[A-Z]/.test(password)) strength++;
    if (/[0-9]/.test(password)) strength++;
    if (/[!@#$%^&*(),.?":{}|<>]/.test(password)) strength++;
    
    strengthMeter.className = 'strength-meter';
    strengthText.className = 'strength-text';
    
    if (strength <= 1) {
        strengthMeter.classList.add('weak');
        strengthText.classList.add('weak');
        strengthText.textContent = 'Weak password';
    } else if (strength <= 3) {
        strengthMeter.classList.add('medium');
        strengthText.classList.add('medium');
        strengthText.textContent = 'Medium password';
    } else {
        strengthMeter.classList.add('strong');
        strengthText.classList.add('strong');
        strengthText.textContent = 'Strong password';
    }
}

// Check if email is disposable
function isDisposableEmail(email) {
    const domain = email.split('@')[1].toLowerCase();
    return disposableEmails.includes(domain);
}

// Populate states based on selected country
function populateStates() {
    const country = fields.country.value;
    const stateSelect = fields.state;
    
    stateSelect.innerHTML = '<option value="">-- Select State --</option>';
    
    if (country && statesByCountry[country]) {
        statesByCountry[country].forEach(state => {
            const option = document.createElement('option');
            option.value = state;
            option.textContent = state;
            stateSelect.appendChild(option);
        });
    }
}

// Populate cities based on selected state
function populateCities() {
    const state = fields.state.value;
    const citySelect = fields.city;
    
    citySelect.innerHTML = '<option value="">-- Select City --</option>';
    
    if (state && citiesByState[state]) {
        citiesByState[state].forEach(city => {
            const option = document.createElement('option');
            option.value = city;
            option.textContent = city;
            citySelect.appendChild(option);
        });
    }
}

// Clear state and city on country change
function clearStateAndCity() {
    fields.state.innerHTML = '<option value="">-- Select State --</option>';
    fields.city.innerHTML = '<option value="">-- Select City --</option>';
}

// Submit form
function submitForm() {
    successMessage.style.display = 'block';
    errorSummary.style.display = 'none';
    
    // Scroll to success message
    successMessage.scrollIntoView({ behavior: 'smooth', block: 'start' });
    
    // Reset form after 2 seconds
    setTimeout(() => {
        form.reset();
        resetForm();
    }, 2000);
}

// Reset form validation state
function resetForm() {
    validationState = {};
    successMessage.style.display = 'none';
    errorSummary.style.display = 'none';
    
    // Remove error classes from all fields
    Object.keys(fields).forEach(key => {
        if (fields[key] instanceof HTMLElement) {
            fields[key].classList.remove('error');
        } else if (fields[key] instanceof NodeList) {
            fields[key].forEach(element => element.classList.remove('error'));
        }
    });
    
    // Clear all error messages
    document.querySelectorAll('.error-message').forEach(el => {
        el.textContent = '';
    });
    
    // Clear strength meter
    const strengthMeter = document.getElementById('strengthMeter');
    const strengthText = document.getElementById('strengthText');
    strengthMeter.className = 'strength-meter';
    strengthText.className = 'strength-text';
    strengthText.textContent = '';
    
    updateSubmitButton();
}
