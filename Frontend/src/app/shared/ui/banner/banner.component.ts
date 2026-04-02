import { Component, Input } from "@angular/core";


@Component({
  selector: 'app-banner',
  templateUrl: './banner.component.html',
  styleUrls: ['./banner.component.css']
})
export class BannerComponent {
  @Input() title = '';
  @Input() subtitle = '';
  @Input() ctaLabel = 'Shop Now';
  @Input() showCta = true;
  @Input() backgroundImage?: string;
  @Input() gradientClass: 'primary' | 'dark' | 'soft' = 'primary';
  @Input() align: 'left' | 'center' = 'left';
}

