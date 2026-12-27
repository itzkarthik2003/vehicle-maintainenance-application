import { Component, OnInit } from '@angular/core';
import { User } from 'src/app/models/user.model';
import { UserdetailsService } from 'src/app/services/userdetails.service';

declare var bootstrap: any;

@Component({
	selector: 'app-adminviewuserdetails',
	templateUrl: './adminviewuserdetails.component.html',
	styleUrls: ['./adminviewuserdetails.component.css']
})
export class AdminviewuserdetailsComponent implements OnInit {

	users: User[] = []
	searchText = ''
	filteredUser: User[] = []
	selectedUserId: number

	constructor(private service: UserdetailsService) { }

	ngOnInit(): void {
		this.getAllUsers()
	}

	getAllUsers() {
		this.service.getAllUsers().subscribe((result) => {
			this.users = result.filter(user => user.userRole != "ADMIN")
			this.filteredUser = this.users;
		})
	}

	search() {
		if (this.searchText.trim() === '') {
			this.filteredUser = [];
		}
		else {
			this.filteredUser = this.users.filter(user =>
				user.username.toLowerCase() === this.searchText.toLowerCase()
			);
		}

		const modalElement = document.getElementById('searchModal');
		if (modalElement) {
			const modal = new bootstrap.Modal(modalElement);
			modal.show();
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
			this.service.deactivateUser(this.selectedUserId).subscribe((result) => {
				this.getAllUsers()
				this.selectedUserId = null
			})
		}
		const modalElement = document.getElementById('confirmDeactivateModal')
		if (modalElement) {
			const modalInstance = bootstrap.Modal.getInstance(modalElement);
			modalInstance?.hide();
		}
	}
}
