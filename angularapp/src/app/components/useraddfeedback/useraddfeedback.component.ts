import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { FeedbackService } from 'src/app/services/feedback.service';

@Component({
	selector: 'app-useraddfeedback',
	templateUrl: './useraddfeedback.component.html',
	styleUrls: ['./useraddfeedback.component.css']
})
export class UseraddfeedbackComponent implements OnInit {

	feedbackForm!: FormGroup;
	showSuccessModal: boolean = false;

	constructor(private fb: FormBuilder, private feedbackservice: FeedbackService, private router: Router) { }

	ngOnInit(): void {
		this.feedbackForm = this.fb.group({
			message: ['', [Validators.required, Validators.minLength(5)]],
			rating: [null, [Validators.required, Validators.min(0), Validators.max(5)]]
		});
	}

	submitFeedback(): void {
		const userId = Number(sessionStorage.getItem('userId'));

		if (!userId) {
			console.error('User ID not found. Please log in.');
			return;
		}

		if (this.feedbackForm.valid) {
			const feedbackData = {
				...this.feedbackForm.value,
				user: {
					userId: userId
				}
			};
			this.feedbackservice.createFeedback(feedbackData).subscribe({
				next: (response) => {
					this.feedbackForm.reset();
					this.showSuccessModal = true;
				},
				error: (error) => {
					console.error('Error saving feedback:', error);
				}
			});
		}
	}

	closeSuccessModal(): void {
		this.showSuccessModal = false;
		this.router.navigate(['/user/viewfeedback']);
	}
}