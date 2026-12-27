import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { User } from 'src/app/models/user.model';
import { UserdetailsService } from 'src/app/services/userdetails.service';

declare var bootstrap: any;

@Component({
	selector: 'app-profile',
	templateUrl: './profile.component.html',
	styleUrls: ['./profile.component.css']
})
export class ProfileComponent implements OnInit {

	user: User = {}
	profileForm: FormGroup
	isEditMode = false
	isUpdated = false
	selectedUserId: number;

	constructor(private router: Router, private service: UserdetailsService, private fb: FormBuilder) { }

	ngOnInit(): void {
		const userId = +sessionStorage.getItem('userId');
		if (userId) {
			this.service.getUserById(userId).subscribe((result) => {
				this.user = result

				this.profileForm = this.fb.group({
					username: [this.user.username],
					email: [this.user.email, [Validators.required, Validators.email]],
					mobileNumber: [this.user.mobileNumber, [Validators.required, Validators.pattern('[0-9]{10}')]]
				})
			})
		}
	}

	toggleEdit() {
		this.isEditMode = !this.isEditMode;
	}

	onSave() {
		if (this.profileForm.valid) {
			const updatedUser: User = {
				...this.user,
				email: this.profileForm.get('email')?.value,
				mobileNumber: this.profileForm.get('mobileNumber')?.value
			};
			this.service.updateUser(updatedUser).subscribe((result) => {
				this.user = updatedUser
				this.isUpdated = true;
				this.isEditMode = false;
				setTimeout(() => {
					this.isUpdated = false;
				}, 3000);
			})
		}
	}

	openDeactivateModal(userId: number) {
		this.selectedUserId = userId;
		const modalElement = document.getElementById('confirmDeactivateModal');
		if (modalElement) {
			const modal = new bootstrap.Modal(modalElement);
			modal.show();
		}
	}

	confirmDeactivate() {
		if (this.selectedUserId != null) {
			this.service.deactivateUser(this.selectedUserId).subscribe(() => {
				this.selectedUserId = null;
			})

			const modalElement = document.getElementById('confirmDeactivateModal')
			if (modalElement) {
				const modalInstance = bootstrap.Modal.getInstance(modalElement);
				modalInstance?.hide();
			}
			setTimeout(() => {
				sessionStorage.clear();
				this.router.navigate(['/home']);
			}, 300);
		}
	}
}