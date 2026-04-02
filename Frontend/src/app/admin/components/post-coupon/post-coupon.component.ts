
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { AdminService } from '../../service/admin.service';
import { Component } from '@angular/core';

@Component({
  selector: 'app-post-coupon',
  templateUrl: './post-coupon.component.html',
  styleUrls: ['./post-coupon.component.css']
})
export class PostCouponComponent {
  couponForm!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private snackBar:MatSnackBar,
    private adminService: AdminService
  ){}

  ngOnInit(){
    this.couponForm = this.fb.group({
      name: [null,[Validators.required]],
      code: [null,[Validators.required]],
      discount: [null,[Validators.required]],
      expirationDate: [null,[Validators.required]],

    })  
  }

  addCoupon(){
    if(this.couponForm.valid){
      // Format date to ISO string (YYYY-MM-DD) for Spring Boot LocalDate
      let expirationDate = null;
      if (this.couponForm.value.expirationDate) {
        const date = new Date(this.couponForm.value.expirationDate);
        expirationDate = date.toISOString().split('T')[0]; // Format as YYYY-MM-DD
      }
      
      const couponData = {
        name: this.couponForm.value.name,
        code: this.couponForm.value.code,
        discount: this.couponForm.value.discount,
        expirationDate: expirationDate,
        active: true
      };
      
      console.log('Posting coupon:', couponData);
      
      this.adminService.addCoupon(couponData).subscribe({
        next: (res: any) => {
          console.log('Coupon response:', res);
          // Coupon entity uses 'code' as primary key (String), not 'id'
          if(res && res.code != null){
            this.snackBar.open('Coupon Posted Successfully !','Close',{
              duration:5000
            });
            this.router.navigateByUrl('/admin/dashboard');
          }else{
            this.snackBar.open('Coupon creation failed: Invalid response','Close',{
              duration:5000,
              panelClass:'error-snackbar'
            });
          }
        },
        error: (err) => {
          console.error('Coupon creation error:', err);
          const errorMessage = err.error?.message || err.message || 'Unknown error occurred';
          this.snackBar.open('Coupon creation failed: ' + errorMessage,'Close',{
            duration:5000,
            panelClass:'error-snackbar'
          });
        }
      });
    }else{
      this.couponForm.markAllAsTouched();
      this.snackBar.open('Please fill all required fields','Close',{
        duration:3000
      });
    }
  }

}
