
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { AdminService } from '../../service/admin.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Component } from '@angular/core';

@Component({
  selector: 'app-post-product',
  templateUrl: './post-product.component.html',
  styleUrls: ['./post-product.component.css']
})
export class PostProductComponent {

  productForm!: FormGroup;
  selectedFile: File | null = null;
  imagepreview: string | ArrayBuffer | null = null;
  listOfCategories: any=[];

  constructor(
    private fb:FormBuilder,
    private router:Router,
    private snackbar:MatSnackBar,
    private adminService: AdminService
  ){}

  onFileSelected(event: any){
    this.selectedFile = event.target.files[0];
    this.previewImage();
  }

  previewImage(){
    if (!this.selectedFile) {
      this.imagepreview = null;
      return;
    }
    const reader = new FileReader();
    reader.onload=()=>{
      this.imagepreview= reader.result;
    }
    reader.readAsDataURL(this.selectedFile);
  }

  ngOnInit():void{
    this.productForm = this.fb.group({
      categoryId :[null,[Validators.required]],
      name :[null,[Validators.required]],
      price :[null,[Validators.required]],
      description :[null,[Validators.required]],
    });
    this.getAllCategories();
  }

  getAllCategories(){
    this.adminService.getAllCategories().subscribe(res=>{
      this.listOfCategories = res;
    })
  }

  addProduct(): void {
    if (!this.selectedFile) {
      this.snackbar.open("Please select an image!", "Close", { duration: 3000 });
      return;
    }
  
    if (this.productForm.valid) {
  
      const productDto = {
        categoryId: this.productForm.get('categoryId')!.value,
        name: this.productForm.get('name')!.value,
        description: this.productForm.get('description')!.value,
        price: this.productForm.get('price')!.value
      };
  
      const formData = new FormData();
      formData.append(
        "productDto",
        new Blob([JSON.stringify(productDto)], { type: "application/json" })
      );

      formData.append("image", this.selectedFile);
      this.adminService.addProduct(formData).subscribe((res) => {
        this.snackbar.open("Product Posted Successfully!", "Close", { duration: 3000 });
        this.router.navigateByUrl("admin/dashboard");
      });
    } else {
      Object.keys(this.productForm.controls).forEach(key => {
        this.productForm.controls[key].markAsDirty();
        this.productForm.controls[key].updateValueAndValidity();
      });
    }
  }

}
