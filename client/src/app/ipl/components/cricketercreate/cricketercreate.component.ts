import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-cricketer-create',
  templateUrl: './cricketercreate.component.html',
  styleUrls: ['./cricketercreate.component.scss'],
})
export class CricketerCreateComponent {
  cricketerForm: FormGroup;
  successMessage = '';
  errorMessage = '';

  constructor(private fb: FormBuilder) {
    this.cricketerForm = this.fb.group({
      cricketerId: ['', [Validators.required]],
      teamId: ['', [Validators.required]],
      cricketerName: [
        '',
        [
          Validators.required,
          Validators.pattern(/^[A-Za-z ]+$/),
          Validators.minLength(2),
          Validators.maxLength(60),
        ],
      ],
      age: [
        null,
        [Validators.required, Validators.min(16), Validators.max(60)],
      ],
      nationality: [
        '',
        [Validators.required, Validators.pattern(/^[A-Za-z ]+$/), Validators.maxLength(40)],
      ],
      experience: [
        0,
        [Validators.required, Validators.min(0), Validators.max(40)],
      ],
      role: ['', [Validators.required]], // e.g., Batter, Bowler, All-rounder, WK
      totalRuns: [
        0,
        [Validators.required, Validators.min(0)],
      ],
      totalWickets: [
        0,
        [Validators.required, Validators.min(0)],
      ],
      email: [
        '',
        [Validators.required, Validators.email],
      ],
    });
  }

  get f() {
    return this.cricketerForm.controls;
  }

  onSubmit(): void {
    this.successMessage = '';
    this.errorMessage = '';

    if (this.cricketerForm.invalid) {
      this.cricketerForm.markAllAsTouched();
      return;
    }

    const { cricketerName } = this.cricketerForm.value;

    if (this.simulateBackendError(cricketerName)) {
      this.errorMessage = 'Cricketer creation failed: duplicate name (simulated).';
      return;
    }

    console.log('Cricketer payload:', this.cricketerForm.value);
    this.successMessage = 'Cricketer created successfully.';
    this.resetForm();
  }

  simulateBackendError(name: string): boolean {
    // Trigger error if the cricketer name matches a predefined condition
    return (name || '').trim().toLowerCase() === 'error player';
  }

  resetForm(): void {
    this.cricketerForm.reset({
      experience: 0,
      totalRuns: 0,
      totalWickets: 0,
    });
  }
}
