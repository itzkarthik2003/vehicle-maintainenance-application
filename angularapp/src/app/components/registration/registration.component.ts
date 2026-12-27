import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';
import { FormBuilder, FormGroup, ValidationErrors, Validators } from '@angular/forms';
import { User } from 'src/app/models/user.model';

declare var bootstrap: any;

@Component({
	selector: 'app-registration',
	templateUrl: './registration.component.html',
	styleUrls: ['./registration.component.css']
})
export class RegistrationComponent implements OnInit {

	registrationForm: FormGroup;
	roles: ['ADMIN', 'USER'];

	constructor(private fb: FormBuilder, private service: AuthService, private router: Router) { }

	ngOnInit(): void {
		this.registrationForm = this.fb.group({
			username: ['', [Validators.required]],
			email: ['', [Validators.required, Validators.email]],
			password: ['', [Validators.required, Validators.pattern('^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$^%&*]).{8,}$')]],
			confirmPassword: ['', [Validators.required]],
			mobileNumber: ['', [Validators.required, Validators.pattern('[0-9]{10}')]]
		}, { validators: [this.passwordMatcher] });
	}

	passwordMatcher(fg: FormGroup): ValidationErrors | null {
		let pwd = fg.get('password').value;
		let cpwd = fg.get('confirmPassword').value;
		if (pwd != cpwd)
			return { 'mismatchError': true };
		return null;
	}

	register() {
		if (this.registrationForm.valid) {
			const formValue = this.registrationForm.value;
			const user: User = {
				...formValue, userRole: 'USER', active: true
			};
			this.service.register(user).subscribe((result) => {
				const modalElement = document.getElementById('successModal');
				if (modalElement) {
					const modal = new bootstrap.Modal(modalElement);
					modal.show();
				}
			})
		}
	}

	goToLogin() {
		const modalElement = document.getElementById('successModal');
		if (modalElement) {
			const modalInstance = bootstrap.Modal.getInstance(modalElement);
			modalInstance?.hide();
		}
		setTimeout(() => {
			this.router.navigate(['/login']);
		}, 300);
	}
}
