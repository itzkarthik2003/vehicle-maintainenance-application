import { Injectable } from '@angular/core';
import {
	HttpRequest,
	HttpHandler,
	HttpEvent,
	HttpInterceptor
} from '@angular/common/http';
import { Observable, TimeoutError, throwError } from 'rxjs';
import { AuthService } from '../services/auth.service';
import { Router } from '@angular/router';
import { catchError, finalize, timeout } from 'rxjs/operators'
import { SpinnerService } from '../services/spinner.service';
@Injectable()
export class AuthInterceptor implements HttpInterceptor {

	constructor(private spinnerService: SpinnerService, private authService: AuthService, private router: Router) { }

	intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
		this.spinnerService.show();
		const token = sessionStorage.getItem('token');
		const excludedUrls = ['/api/login', '/api/register'];
		const shouldExclude = excludedUrls.some(url => req.url.includes(url));

		if (token && !shouldExclude) {
			let decodedToken = this.authService.decodeToken(token);
			const currentDate = new Date();
			const diffInMs = decodedToken.exp * 1000 - currentDate.getTime();
			if (diffInMs <= 0) {
				alert("Your session has expired!!!! Please login again.");
				this.authService.logout();
			}
			const cloned = req.clone({
				headers: req.headers.set('Authorization', `Bearer ${token}`)
			});
			return next.handle(cloned).pipe(
				timeout(20000),
				catchError((error) => {
					if (error instanceof TimeoutError) {
						this.router.navigate(['/error']);
					}
					return throwError(() => error);
				}),
				finalize(() => { this.spinnerService.hide() })
			);
		}
		else {
			return next.handle(req).pipe(
				finalize(() => { this.spinnerService.hide() })
			);
		}
	}
}