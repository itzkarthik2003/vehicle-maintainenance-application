import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { ErrorComponent } from './components/error/error.component';
import { RegistrationComponent } from './components/registration/registration.component';
import { LoginComponent } from './components/login/login.component';
import { ProfileComponent } from './components/profile/profile.component';
import { AdminviewappointmentComponent } from './components/adminviewappointment/adminviewappointment.component';
import { AdminviewfeedbackComponent } from './components/adminviewfeedback/adminviewfeedback.component';
import { UserviewfeedbackComponent } from './components/userviewfeedback/userviewfeedback.component';
import { UserviewappointmentComponent } from './components/userviewappointment/userviewappointment.component';
import { AdminaddserviceComponent } from './components/adminaddservice/adminaddservice.component';
import { AdminviewserviceComponent } from './components/adminviewservice/adminviewservice.component';
import { AdminviewuserdetailsComponent } from './components/adminviewuserdetails/adminviewuserdetails.component';
import { UseraddappointmentComponent } from './components/useraddappointment/useraddappointment.component';
import { UseraddfeedbackComponent } from './components/useraddfeedback/useraddfeedback.component';
import { AuthguardService } from './components/authguard/authguard.service';

const routes: Routes = [
	{ path: 'home', component: HomeComponent },
	{ path: '', redirectTo: '/home', pathMatch: 'full' },
	{ path: 'profile', component: ProfileComponent },
	{ path: 'register', component: RegistrationComponent },
	{ path: 'login', component: LoginComponent },

	{ path: 'admin/viewappointment', component: AdminviewappointmentComponent, canActivate: [AuthguardService], data: { expectedRole: 'ADMIN' } },
	{ path: 'admin/viewfeedback', component: AdminviewfeedbackComponent, canActivate: [AuthguardService], data: { expectedRole: 'ADMIN' } },
	{ path: 'admin/viewservice', component: AdminviewserviceComponent, canActivate: [AuthguardService], data: { expectedRole: 'ADMIN' } },
	{ path: 'admin/addservice', component: AdminaddserviceComponent, canActivate: [AuthguardService], data: { expectedRole: 'ADMIN' } },
	{ path: 'admin/addservice/:id', component: AdminaddserviceComponent, canActivate: [AuthguardService], data: { expectedRole: 'ADMIN' } },
	{ path: 'admin/viewuserdetails', component: AdminviewuserdetailsComponent, canActivate: [AuthguardService], data: { expectedRole: 'ADMIN' } },

	{ path: 'user/viewappointment', component: UserviewappointmentComponent, canActivate: [AuthguardService], data: { expectedRole: 'USER' } },
	{ path: 'user/addappointment', component: UseraddappointmentComponent, canActivate: [AuthguardService], data: { expectedRole: 'USER' } },
	{ path: 'user/viewfeedback', component: UserviewfeedbackComponent, canActivate: [AuthguardService], data: { expectedRole: 'USER' } },
	{ path: 'user/addfeedback', component: UseraddfeedbackComponent, canActivate: [AuthguardService], data: { expectedRole: 'USER' } },

	{ path: 'error', component: ErrorComponent },
	{ path: '**', redirectTo: '/error', pathMatch: 'full' }
];

@NgModule({
	imports: [RouterModule.forRoot(routes)],
	exports: [RouterModule]
})
export class AppRoutingModule { }