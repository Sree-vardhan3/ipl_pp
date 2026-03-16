
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-team-create',
  templateUrl: './teamcreate.component.html',
  styleUrls: ['./teamcreate.component.scss'],
})
export class TeamCreateComponent {
  teamForm: FormGroup;
  successMessage = '';
  errorMessage = '';

  constructor(private fb: FormBuilder) {
    this.teamForm = this.fb.group({
      teamId: ['', [Validators.required]],
      teamName: [
        '',
        [
          Validators.required,
          // No special characters allowed (spaces allowed)
          Validators.pattern(/^[A-Za-z0-9 ]+$/),
          Validators.minLength(2),
          Validators.maxLength(40),
        ],
      ],
      ownerName: [
        '',
        [
          Validators.required,
          Validators.pattern(/^[A-Za-z ]+$/),
          Validators.minLength(2),
          Validators.maxLength(60),
        ],
      ],
      homeGround: ['', [Validators.required, Validators.maxLength(60)]],
      coach: ['', [Validators.required, Validators.maxLength(60)]],
      championships: [
        0,
        [Validators.required, Validators.min(0), Validators.max(100)],
      ],
      establishedYear: [
        '',
        [
          Validators.required,
          Validators.pattern(/^(18|19|20)\d{2}$/), // simple year check
        ],
      ],
    });
  }

  get f() {
    return this.teamForm.controls;
  }

  onSubmit(): void {
    this.successMessage = '';
    this.errorMessage = '';

    if (this.teamForm.invalid) {
      this.teamForm.markAllAsTouched();
      return;
    }

    const { teamName } = this.teamForm.value;

    if (this.simulateBackendError(teamName)) {
      this.errorMessage = 'Team creation failed: team name already exists (simulated).';
      return;
    }

    console.log('Team payload:', this.teamForm.value);
    this.successMessage = 'Team created successfully.';
    this.resetForm();
  }

  simulateBackendError(teamName: string): boolean {
    // Reject if teamName equals 'Invalid@Team' or 'Existing Team'
    return /[^A-Za-z0-9 ]/.test(teamName || '') || (teamName || '').toLowerCase() === 'existing team';
  }

  resetForm(): void {
    this.teamForm.reset({
      championships: 0,
    });
  }
}