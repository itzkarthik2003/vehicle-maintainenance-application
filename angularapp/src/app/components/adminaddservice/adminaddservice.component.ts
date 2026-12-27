import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { VehicleMaintenance } from 'src/app/models/vehicle-maintenance.model';
import { VehicleService } from 'src/app/services/vehicle.service';

@Component({
	selector: 'app-adminaddservice',
	templateUrl: './adminaddservice.component.html',
	styleUrls: ['./adminaddservice.component.css']
})
export class AdminaddserviceComponent implements OnInit {

	showAddSuccess: boolean = false
	serviceForm: FormGroup

	animationClass: string = '';

	constructor(private fb: FormBuilder, private service: VehicleService, private route: Router, private aroute: ActivatedRoute) { }

	onSubmit() {
		let data: VehicleMaintenance = this.serviceForm.value as VehicleMaintenance;
		data.available = true
		this.service.addService(data).subscribe(
			(data) => {
				this.showAddSuccess = true
			}
		)
	}

	closeSuccess() {
		this.route.navigate(["/admin/viewservice"])
	}

	ngOnInit(): void {
		this.serviceForm = this.fb.group(
			{
				serviceName: ['', Validators.required],
				servicePrice: ['', Validators.required],
				typeOfVehicle: ['', Validators.required]
			}
		)
		setTimeout(() => {
			this.animationClass = 'animate__animated animate__flipInY';
		}, 100);
	}
}
