
import { AdminService } from '../../service/admin.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Component } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent {
  products: any[] = [];
  searchProductForm!: FormGroup;

  metrics = {
    totalOrders: 0,
    totalRevenue: 0,
    totalProducts: 0,
    totalCustomers: 0
  };

  recentOrders: any[] = [];

  constructor(private adminService: AdminService,
    private fb: FormBuilder,
    private snackbar:MatSnackBar) { }

  ngOnInit() {
    this.getAllProducts();
    this.loadOrdersSummary();
    this.searchProductForm = this.fb.group({
      title: [null,[Validators.required]]
    });
  }

  getAllProducts() {
    this.products = [];
    this.adminService.getAllProducts().subscribe((res: any[]) => {
      res.forEach((element: any) => {
        element.processedImg = 'data:image/jpeg;base64,' + element.image;
        this.products.push(element);
      });
      this.metrics.totalProducts = this.products.length;
    });
  }
  

  submitForm() {
    this.products = [];
    const title = this.searchProductForm.get('title')!.value;
  
    this.adminService.getAllProductsByName(title).subscribe((res: any[]) => {
      res.forEach((element: any) => {
        element.processedImg = 'data:image/jpeg;base64,' + element.image;
        this.products.push(element);
      });
    });
  }
  

  onEditProduct(productId: any) {
    console.log('Edit button clicked - productId:', productId);
    // Verify productId is valid
    if (!productId || productId === 0) {
      console.error('Invalid productId:', productId);
      this.snackbar.open('Invalid product ID', 'Close', {
        duration: 3000
      });
    }
  }

  deleteProduct(productId:any){
    this.adminService.deleteProduct(productId).subscribe(res=>{
      if(res==null) {
        this.snackbar.open('Product Deleted Successfully!','Close',{
          duration:5000
        });
        this.getAllProducts();
      }else{
        this.snackbar.open(res.message,'Close',{
          duration:5000,
          panelClass:'error-snackbar'
        });
      }
    })
  }

  private loadOrdersSummary() {
    this.adminService.getPlacedOrders().subscribe((orders: any[]) => {
      this.recentOrders = orders.slice(0, 5);
      this.metrics.totalOrders = orders.length;
      this.metrics.totalRevenue = orders
        .map(o => o.amount || 0)
        .reduce((a, b) => a + b, 0);
      // Placeholder – you can replace with real users count if you expose it
      this.metrics.totalCustomers = new Set(orders.map(o => o.userName)).size;
    });
  }



}
