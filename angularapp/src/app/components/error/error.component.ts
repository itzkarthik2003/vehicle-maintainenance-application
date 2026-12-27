import { Component, OnInit, ViewChild } from '@angular/core';
import { Router } from '@angular/router';

@Component({
	selector: 'app-error',
	templateUrl: './error.component.html',
	styleUrls: ['./error.component.css']
})
export class ErrorComponent implements OnInit {

	statusCode: string = "Error";
	message: string = "Oops! Something went wrong";

	constructor(private router: Router) { }

	ngOnInit() {
	}

	goToHome() {
		this.router.navigate(['/home']);
	}
}