import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Feedback } from '../models/feedback.model';
import { apiUrl } from 'src/app.constant';

@Injectable({
	providedIn: 'root'
})
export class FeedbackService {

	constructor(private client: HttpClient) { }

	createFeedback(feedback: Feedback): Observable<Feedback> {
		return this.client.post<Feedback>(`${apiUrl}/feedback`, feedback);
	}

	getAllFeedback(): Observable<Feedback[]> {
		return this.client.get<Feedback[]>(`${apiUrl}/feedback`);
	}

	getFeedbackByUserId(userId: number): Observable<Feedback[]> {
		return this.client.get<Feedback[]>(`${apiUrl}/feedback/user/${userId}`);
	}

	updateFeedback(feedbackId: number, feedback: Feedback): Observable<Feedback> {
		return this.client.put<Feedback>(`${apiUrl}/feedback/${feedbackId}`, feedback);
	}

	deleteFeedback(feedbackId: number): Observable<void> {
		return this.client.delete<void>(`${apiUrl}/feedback/${feedbackId}`);
	}
}
