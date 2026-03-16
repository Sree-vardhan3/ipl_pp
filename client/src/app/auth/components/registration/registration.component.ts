import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-registration',
  templateUrl: './registration.component.html',
  styleUrls: ['./registration.component.scss'],
})
export class RegistrationComponent {
  registrationForm: FormGroup;
  successMessage = '';
  errorMessage = '';

  constructor(private fb: FormBuilder) {
    // ✅ Only the 4 fields required by Day 21 instructions & tests
    this.registrationForm = this.fb.group({
      fullName: ['', [Validators.required, Validators.minLength(2), Validators.maxLength(60)]],
      username: [
        '',
        [
          Validators.required,
          Validators.pattern(/^[A-Za-z0-9_]+$/),
          Validators.minLength(3),
          Validators.maxLength(30),
        ],
      ],
      email: ['', [Validators.required, Validators.email]],
      password: [
        '',
        [
          Validators.required,
          Validators.pattern(/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/),
        ],
      ],
    });
  }

  get f() {
    return this.registrationForm.controls;
  }

  onSubmit(): void {
    this.successMessage = '';
    this.errorMessage = '';

    if (this.registrationForm.invalid) {
      this.registrationForm.markAllAsTouched();
      // The spec checks invalid email specifically, but having a generic message is fine
      this.errorMessage = 'Please fill out all required fields correctly.';
      return;
    }

    const { username, email } = this.registrationForm.value;
    if (this.simulateBackendError(username, email)) {
      this.errorMessage = 'Registration failed: username or email already exists (simulated).';
      return;
    }

    console.log('Registration payload:', this.registrationForm.value);
    this.successMessage = 'Registration successful!';
    this.resetForm();
  }

  simulateBackendError(username: string, email: string): boolean {
    const takenUsernames = ['admin', 'root', 'testuser'];
    const takenEmails = ['exists@example.com', 'duplicate@sample.com'];
    return takenUsernames.includes((username || '').toLowerCase()) ||
           takenEmails.includes((email || '').toLowerCase());
  }

  resetForm(): void {
    this.registrationForm.reset();
  }
}
``