import { Component } from '@angular/core';
import { ApiService } from '../../services/api.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-home',
  templateUrl: './home.page.html',
  styleUrls: ['./home.page.scss'],
})
export class HomePage {
  balance: number = 0;

  constructor(private api: ApiService, private router: Router) {}

  ionViewWillEnter() {
    const username = localStorage.getItem('username');
    if (username) {
      this.api.getWallet(username).subscribe({
        next: (res) => this.balance = res.balance,
        error: () => alert('Failed to fetch wallet balance'),
      });
    } else {
      alert('Please login first');
      this.router.navigate(['/login']);
    }
  }
}
