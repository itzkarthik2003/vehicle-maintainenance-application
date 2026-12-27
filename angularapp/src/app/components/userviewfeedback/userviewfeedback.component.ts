import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Feedback } from 'src/app/models/feedback.model';
import { FeedbackService } from 'src/app/services/feedback.service';

@Component({
	selector: 'app-userviewfeedback',
	templateUrl: './userviewfeedback.component.html',
	styleUrls: ['./userviewfeedback.component.css']
})
export class UserviewfeedbackComponent implements OnInit {

	feedbacks: Feedback[] = [];
	showDialog = false;
	selectedFeedbackId: number | null = null;

	constructor(private feedbackservice: FeedbackService, private router: Router) { }

	ngOnInit(): void {
		const userId = sessionStorage.getItem('userId');
		if (!userId) {
			console.error('User not logged in. Redirecting to login page.');
			this.router.navigate(['/login']);
		} else {
			this.loadUserFeedbacks(Number(userId));
		}
	}

	loadUserFeedbacks(userId: number): void {
		this.feedbackservice.getFeedbackByUserId(userId).subscribe({
			next: (data) => this.feedbacks = data,
			error: (err) => console.error('Error loading feedbacks:', err)
		});
	}

	confirmDelete(feedbackId: number): void {
		this.selectedFeedbackId = feedbackId;
		this.showDialog = true;
	}

	cancelDelete(): void {
		this.showDialog = false;
		this.selectedFeedbackId = null;
	}

	deleteFeedback(): void {
		if (this.selectedFeedbackId !== null) {
			this.feedbackservice.deleteFeedback(this.selectedFeedbackId).subscribe({
				next: () => {
					this.feedbacks = this.feedbacks.filter(f => f.feedbackId !== this.selectedFeedbackId);
					this.cancelDelete();
				},
				error: (err) => console.error('Error deleting feedback:', err)
			});
		}
	}
}