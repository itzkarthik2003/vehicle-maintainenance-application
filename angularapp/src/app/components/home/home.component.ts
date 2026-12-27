import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
	selector: 'app-home',
	templateUrl: './home.component.html',
	styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {

	role: string | null = null

	constructor(private router: Router) { }

	ngOnInit(): void {
		this.role = sessionStorage.getItem('role');
	}

	handleCarouselAction() {
		if (!this.role)
			this.router.navigate(['/login'])
		else if (this.role == 'ADMIN')
			this.router.navigate(['/admin/viewappointment'])
		else if (this.role == 'USER')
			this.router.navigate(['/user/addappointment'])
	}
}