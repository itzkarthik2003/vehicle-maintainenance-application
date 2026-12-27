import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FeedbackService } from 'src/app/services/feedback.service';

@Component({
	selector: 'app-adminviewfeedback',
	templateUrl: './adminviewfeedback.component.html',
	styleUrls: ['./adminviewfeedback.component.css']
})
export class AdminviewfeedbackComponent implements OnInit {

	feedbacks: any[] = [];
	selectedUser: any = null;
	showModal: boolean = false;

	animationClass = 'flip-card';

	constructor(private feedbackservice: FeedbackService, private router: Router) { }

	ngOnInit(): void {
		this.loadFeedbacks();
		setTimeout(() => {
			this.animationClass = 'animate__animated animate__flipInY';
		}, 100);
	}

	loadFeedbacks(): void {
		this.feedbackservice.getAllFeedback().subscribe({
			next: (data) => {
				this.feedbacks = data;
			},
			error: (err) => console.error('Error fetching feedbacks:', err)
		});
	}

	openModal(user: any): void {
		this.selectedUser = user;
		this.showModal = true;
	}

	closeModal(): void {
		this.selectedUser = null;
		this.showModal = false;
	}

	showUserProfile(userId: string): void {
		this.router.navigate(['/admin/user-profile', userId]);
	}
}