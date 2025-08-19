import { Injectable } from "@angular/core";
import { AuthServiceService } from "../auth-service.service";
import { HttpEvent, HttpHandler, HttpInterceptor, HttpRequest } from "@angular/common/http";
import { Observable } from "rxjs";

@Injectable()
export class AuthInterceptor implements HttpInterceptor {
  constructor(private auth: AuthServiceService) {}

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    const jwt = this.auth.getToken();
    if (jwt) {
      req = req.clone({
        headers: req.headers.set('Authorization', `Bearer ${jwt}`)
      });
    }
    return next.handle(req);
  }
}
