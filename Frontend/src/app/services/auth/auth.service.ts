import { HttpClient, HttpHeaders } from '@angular/common/http';

import { Observable, map } from 'rxjs';
import { UserStorageService } from '../storage/user-storage.service';
import { Injectable } from '@angular/core';

const BASIC_URL = "http://localhost:9005/auth/";

@Injectable({ providedIn: 'root' })
export class AuthService {

  constructor(
    private http: HttpClient,
    private userStorageService: UserStorageService
  ) {}

  register(data: any): Observable<any> {
    return this.http.post(BASIC_URL + "sign-up", data);
  }

  login(username: string, password: string): Observable<boolean> {

    return this.http.post(BASIC_URL + "authenticate",
      { username, password },
      { observe: 'response' }
    ).pipe(
      map(res => {
        const token = res.headers.get('authorization')?.substring(7);
        const user = res.body;

        if (token && user) {
          this.userStorageService.saveToken(token);
          this.userStorageService.saveUser(user);
          return true;
        }
        return false;
      })
    );
  }


  getOrderByTrackingId(trackingId: number): Observable<any> {
    return this.http.get(BASIC_URL + `order/${trackingId}`);
  }
}
