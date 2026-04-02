import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { UserStorageService } from '../../services/storage/user-storage.service';
import { Injectable } from '@angular/core';

const BASIC_URL = "http://localhost:9005";

@Injectable({
  providedIn: 'root'
})
export class AdminService {

  constructor(private http: HttpClient) {}

  addCategory(categoryDto: any): Observable<any> {
    return this.http.post(BASIC_URL + '/product/admin/category', categoryDto, {
      headers: this.createAuthorizationHeader()
    });
  }

  getAllCategories(): Observable<any> {
    return this.http.get(BASIC_URL + '/product/admin/category', {
      headers: this.createAuthorizationHeader()
    });
  }


  addProduct(productDto: any): Observable<any> {
    // For FormData (multipart), don't set Content-Type - browser will set it with boundary
    const token = UserStorageService.getToken();
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
      // Don't set Content-Type for FormData - let browser handle it
    });
    return this.http.post(BASIC_URL + '/product/admin', productDto, {
      headers: headers
    });
  }

  updateProduct(productId: any, productDto: any): Observable<any> {
    // For FormData (multipart), don't set Content-Type - browser will set it with boundary
    const token = UserStorageService.getToken();
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
      // Don't set Content-Type for FormData - let browser handle it
    });
    return this.http.put(BASIC_URL + `/product/admin/${productId}`, productDto, {
      headers: headers
    });
  }

  getAllProducts(): Observable<any> {
    return this.http.get(BASIC_URL + '/product', {
      headers: this.createAuthorizationHeader()
    });
  }

  getProductById(productId: any): Observable<any> {
    return this.http.get(BASIC_URL + `/product/${productId}`, {
      headers: this.createAuthorizationHeader()
    });
  }

  getAllProductsByName(name: any): Observable<any> {
    return this.http.get(BASIC_URL + `/product/search/${name}`, {
      headers: this.createAuthorizationHeader()
    });
  }

  deleteProduct(productId: any): Observable<any> {
    return this.http.delete(BASIC_URL + `/product/admin/${productId}`, {
      headers: this.createAuthorizationHeader()
    });
  }

  addCoupon(couponDto: any): Observable<any> {
    console.log('AdminService - addCoupon called with:', couponDto);
    return this.http.post(BASIC_URL + '/api/admin/coupons', couponDto, {
      headers: this.createAuthorizationHeader()
    });
  }

  getCoupons(): Observable<any> {
    return this.http.get(BASIC_URL + '/api/admin/coupons', {
      headers: this.createAuthorizationHeader()
    });
  }

  getPlacedOrders(): Observable<any> {
    return this.http.get(BASIC_URL + '/api/admin/placedOrders', {
      headers: this.createAuthorizationHeader()
    });
  }

  changeOrderStatus(orderId: number, status: string): Observable<any> {
    return this.http.put(BASIC_URL + `/api/admin/order/${orderId}/${status}`, {}, {
      headers: this.createAuthorizationHeader()
    });
  }

  postFAQ(productId: number, faqFto: string): Observable<any> {
    return this.http.post(BASIC_URL + `/api/admin/faq/${productId}`, faqFto, {
      headers: this.createAuthorizationHeader()
    });
  }

  getAnalytics(): Observable<any> {
    return this.http.get(BASIC_URL + '/api/admin/order/analytics', {
      headers: this.createAuthorizationHeader()
    });
  }

  private createAuthorizationHeader(): HttpHeaders {
    const token = UserStorageService.getToken();
    if (!token) {
      console.warn('No authorization token found');
    }
    return new HttpHeaders({
      'Authorization': 'Bearer ' + token,
      'Content-Type': 'application/json'
    });
  }
}
