
import { MatSnackBar } from '@angular/material/snack-bar';
import { CustomerService } from '../../services/customer.service';
import { ActivatedRoute } from '@angular/router';
import { UserStorageService } from '../../../services/storage/user-storage.service';
import { Component } from '@angular/core';

@Component({
  selector: 'app-view-product-detail',
  templateUrl: './view-product-detail.component.html',
  styleUrls: ['./view-product-detail.component.css']
})
export class ViewProductDetailComponent {

  productId: number = this.activatedRoute.snapshot.params["productId"];


  product: any;
  FAQS: any[] = [];
  reviews: any[] = [];

  ngOnInit() { this.getProductDetailById(); }

  constructor(private snackBar: MatSnackBar,
    private customerService: CustomerService,
    private activatedRoute: ActivatedRoute) { }

  getProductDetailById() {
    this.customerService.getProductDetailById(this.productId).subscribe(res => {
      this.product = res;
      // Handle image - Product entity has 'image' as byte array
      if (res.image) {
        this.product.processedImg = 'data:image/jpeg;base64,' + this.arrayBufferToBase64(res.image);
      } else {
        this.product.processedImg = 'assets/no-image.png';
      }
      
      // Initialize empty arrays if backend doesn't return FAQ/reviews
      this.FAQS = res.faqDtoList || [];
      this.reviews = res.reviewDtoList || [];
      
      if (res.reviewDtoList) {
        res.reviewDtoList.forEach((element:any) => {
          if (element.returnedImg) {
            element.processedImg = 'data:image/png;base64,' + element.returnedImg;
          }
          this.reviews.push(element);
        });
      }
    }, error => {
      console.error('Error loading product details:', error);
      this.snackBar.open('Failed to load product details', 'Close', {
        duration: 5000
      });
    })
  }

  private arrayBufferToBase64(buffer: any): string {
    if (typeof buffer === 'string') {
      return buffer;
    }
    let binary = '';
    const bytes = new Uint8Array(buffer);
    const len = bytes.byteLength;
    for (let i = 0; i < len; i++) {
      binary += String.fromCharCode(bytes[i]);
    }
    return window.btoa(binary);
  }

  addToWishlist(){
    const wishListDto = {
      productId : this.productId,
      userId : UserStorageService.getUserId()
    }
    this.customerService.addProductToWishlist(wishListDto).subscribe({
      next: (res) => {
        if(res.id != null){
          this.snackBar.open('Product Added to wishlist Successfully!','Close',{
            duration:5000
          });
        }
      },
      error: (err) => {
        if (err.status === 400 && err.error && err.error.includes("already in wishlist")) {
          this.snackBar.open("Already in Wishlist","Close",{
            duration:5000
          });
        } else {
          this.snackBar.open("Failed to add to wishlist","Close",{
            duration:5000
          });
        }
      }
    })
  }



}
