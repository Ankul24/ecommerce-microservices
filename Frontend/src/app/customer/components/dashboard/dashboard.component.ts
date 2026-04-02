
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { CustomerService } from '../../services/customer.service';
import { Component } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent {
  products: any[] = [];
  searchProductForm!: FormGroup;

  constructor(private customerService: CustomerService,
    private fb: FormBuilder,
    private snackbar:MatSnackBar) { }

  ngOnInit() {
    this.getAllProducts();
    this.searchProductForm = this.fb.group({
      title: [null,[Validators.required]]
    })
  }

  getAllProducts() {
    this.products = [];
  
    this.customerService.getAllProducts().subscribe((res: any[]) => {
      res.forEach((element: any) => {
        element.processedImg = element.image
          ? 'data:image/jpeg;base64,' + element.image
          : 'assets/no-image.png';
  
        this.products.push(element);
      });
    });
  }
  

  submitForm(){
    this.products = [];
    const title= this.searchProductForm.get('title')!.value;
    this.customerService.getAllProductsByName(title).subscribe(res => {
      res.forEach((element: any) => {
        element.processedImg = 'data:image/jpeg;base64,' + element.image;
        this.products.push(element);
      });
    })
  }

  addToCart(id:any){
    this.customerService.addToCart(id).subscribe(res=>{
      this.snackbar.open("Product added to cart Successfully!","Close",{
        duration:5000
      })
    })
  }

  filterByCategory(categoryName: string) {
    this.products = [];

    this.customerService.getProductsByCategoryName(categoryName).subscribe({
      next: (res: any[]) => {
        res.forEach((element: any) => {
          element.processedImg = element.image
            ? 'data:image/jpeg;base64,' + element.image
            : 'assets/no-image.png';

          this.products.push(element);
        });

        this.snackbar.open(`Showing products in: ${categoryName}`, "Close", {
          duration: 3000
        });
      },
      error: (err) => {
        console.log(err);
        this.snackbar.open("No products found for this category!", "Close", {
          duration: 4000
        });
      }
    });
  }


}
