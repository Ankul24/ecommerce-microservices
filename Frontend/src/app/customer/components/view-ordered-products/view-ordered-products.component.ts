
import { ActivatedRoute } from '@angular/router';
import { CustomerService } from '../../services/customer.service';
import { Component } from '@angular/core';

@Component({
  selector: 'app-view-ordered-products',
  templateUrl: './view-ordered-products.component.html',
  styleUrls: ['./view-ordered-products.component.css']
})
export class ViewOrderedProductsComponent {

  orderId: any = this.activatedRoute.snapshot.params['orderId'];
  ordererdProductDetailsList: any[] = [];
  totalAmount: any;

  constructor(private activatedRoute:ActivatedRoute,
    private customerService: CustomerService){}

    ngOnInit(){
      this.getOrderedProductDetailsByOrderId();
    }
  
  getOrderedProductDetailsByOrderId(){
    this.customerService.getOrderedProducts(this.orderId).subscribe(res=>{
      res.productDtoList.forEach((element:any) => {
        element.processedImg = 'data:image/jpeg;base64,'+element.byteImg;
        this.ordererdProductDetailsList.push(element);
      });
      this.totalAmount = res.orderAmount;
    })
  }

}
