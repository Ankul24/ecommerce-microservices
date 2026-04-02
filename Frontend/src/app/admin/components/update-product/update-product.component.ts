import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AdminService } from '../../service/admin.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Component } from '@angular/core';

@Component({
  selector: 'app-update-product',
  templateUrl: './update-product.component.html',
  styleUrls: ['./update-product.component.css']
})
export class UpdateProductComponent {

  productForm!: FormGroup;
  selectedFile: File | null = null;

  imagepreview: string | ArrayBuffer | null = null;
  existingImage: string | null = null;

  listOfCategories: any[] = [];

  productId!: number;
  imgChanged = false;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private snackbar: MatSnackBar,
    private adminService: AdminService,
    private activatedRoute: ActivatedRoute
  ) {}

  ngOnInit(): void {
    // Try to get 'id' parameter, fallback to 'productId' for compatibility
    const routeId = this.activatedRoute.snapshot.paramMap.get('id') || 
                    this.activatedRoute.snapshot.paramMap.get('productId');
    this.productId = Number(routeId);
    
    // Debug: Log the productId to verify it's correct
    console.log('Edit Product - productId from route:', this.productId);
    
    if (!this.productId || this.productId === 0) {
      this.snackbar.open('Invalid product ID', 'Close', {
        duration: 4000
      });
      this.router.navigateByUrl('/admin/dashboard');
      return;
    }

    this.productForm = this.fb.group({
      categoryId: [null, [Validators.required]],
      name: [null, [Validators.required]],
      price: [null, [Validators.required]],
      description: [null, [Validators.required]]
    });

    this.getAllCategories();
    this.getProductById();
  }

  getAllCategories() {
    this.adminService.getAllCategories().subscribe({
      next: (res: any[]) => {
        this.listOfCategories = res;
      },
      error: (err) => {
        console.log(err);
      }
    });
  }

  getProductById() {
    console.log('Fetching product with ID:', this.productId);
    this.adminService.getProductById(this.productId).subscribe({
      next: (res: any) => {
        console.log('Product data received:', res);
        if (res) {
          this.productForm.patchValue({
            name: res.name,
            description: res.description,
            price: res.price,
            categoryId: res.category?.id
          });
          this.existingImage = res.image
            ? 'data:image/jpeg;base64,' + res.image
            : null;
        } else {
          this.snackbar.open("Product not found", "Close", {
            duration: 4000
          });
          this.router.navigateByUrl('/admin/dashboard');
        }
      },
      error: (err) => {
        console.error('Error loading product:', err);
        this.snackbar.open("Failed to load product details: " + (err.error?.message || err.message || 'Unknown error'), "Close", {
          duration: 5000
        });
        this.router.navigateByUrl('/admin/dashboard');
      }
    });
  }

  onFileSelected(event: any) {
    this.selectedFile = event.target.files?.[0] || null;
    this.imgChanged = true;
    this.previewImage();
  }

  previewImage() {
    if (!this.selectedFile) {
      this.imagepreview = null;
      return;
    }

    const reader = new FileReader();
    reader.onload = () => {
      this.imagepreview = reader.result;
    };
    reader.readAsDataURL(this.selectedFile);
  }

  updateProduct(): void {
    if (this.productForm.invalid) {
      Object.keys(this.productForm.controls).forEach((key) => {
        this.productForm.controls[key].markAsTouched();
      });
      return;
    }

    const formData = new FormData();

    // ✅ VERY IMPORTANT: backend expects "productDto" as JSON
    const productDto = {
      name: this.productForm.value.name,
      description: this.productForm.value.description,
      price: this.productForm.value.price,
      categoryId: this.productForm.value.categoryId
    };

    formData.append(
      "productDto",
      new Blob([JSON.stringify(productDto)], { type: "application/json" })
    );

    // ✅ VERY IMPORTANT: backend expects file key = "image"
    if (this.imgChanged && this.selectedFile) {
      formData.append("image", this.selectedFile);
    }

    console.log('Updating product with ID:', this.productId, 'FormData:', productDto);
    this.adminService.updateProduct(this.productId, formData).subscribe({
      next: (res: any) => {
        console.log('Product updated successfully:', res);
        this.snackbar.open("Product Updated Successfully!", "Close", {
          duration: 4000
        });
        this.router.navigateByUrl('/admin/dashboard');
      },
      error: (err) => {
        console.error('Update error:', err);
        this.snackbar.open("Update Failed: " + (err.error?.message || err.message || 'Unknown error'), "Close", {
          duration: 5000
        });
      }
    });
  }
}
