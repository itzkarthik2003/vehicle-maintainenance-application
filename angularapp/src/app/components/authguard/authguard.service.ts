import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, Router, RouterStateSnapshot, UrlTree } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { Observable } from 'rxjs';

@Injectable({
	providedIn: 'root'
})
export class AuthguardService implements CanActivate {

	constructor(private service: AuthService, private router: Router) { }

	canActivate(
		route: ActivatedRouteSnapshot,
		state: RouterStateSnapshot): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {

		if (this.service.isLoggedIn()) {
			const expectedRole = route.data['expectedRole'];
			const actualRole = this.service.getRole();
			if (expectedRole && actualRole !== expectedRole) {
				this.router.navigate(['/error']);
				return false;
			}
			return true;
		}
		else {
			this.router.navigate(['/login'], { queryParams: { returnUrl: state.url } });
			return false;
		}
	}
}
