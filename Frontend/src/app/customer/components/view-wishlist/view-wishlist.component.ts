
import { Component } from '@angular/core';
import { CustomerService } from '../../services/customer.service';
import { UserStorageService } from '../../../services/storage/user-storage.service';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-view-wishlist',
  templateUrl: './view-wishlist.component.html',
  styleUrls: ['./view-wishlist.component.css']
})
export class ViewWishlistComponent {
  products: any[] = [];

  constructor(
    private customerService: CustomerService,
    private snackBar: MatSnackBar
  ) { }

  ngOnInit(){
    this.getWishlistByUserId();
  }

  getWishlistByUserId(){
    this.products = [];
    this.customerService.getWishlistByUserId().subscribe({
      next: (res: any) => {
        if (res.items && res.items.length > 0) {
          res.items.forEach((element:any) => {
            element.processedImg = element.returnedImg 
              ? 'data:image/jpeg;base64,' + element.returnedImg
              : 'assets/no-image.png';
            this.products.push(element);
          });
        }
      },
      error: (err) => {
        console.error('Error loading wishlist:', err);
        this.snackBar.open('Failed to load wishlist', 'Close', {
          duration: 5000
        });
      }
    });
  }

  removeFromWishlist(productId: number) {
    const userId = UserStorageService.getUserId();
    this.customerService.removeFromWishlist(userId, productId).subscribe({
      next: () => {
        this.snackBar.open('Product removed from wishlist', 'Close', {
          duration: 5000
        });
        this.getWishlistByUserId(); // Refresh the list
      },
      error: (err) => {
        console.error('Error removing from wishlist:', err);
        this.snackBar.open('Failed to remove from wishlist', 'Close', {
          duration: 5000
        });
      }
    });
  }
}
