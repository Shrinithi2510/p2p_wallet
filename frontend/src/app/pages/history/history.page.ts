import { Component } from '@angular/core';
import { ApiService } from '../../services/api.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-history',
  templateUrl: './history.page.html',
  styleUrls: ['./history.page.scss'],
})
export class HistoryPage {
  transactions: any[] = [];

  constructor(private api: ApiService, private router: Router) {}

  ionViewWillEnter() {
    const username = localStorage.getItem('username');
    if (username) {
      this.api.getTransactions(username).subscribe({
        next: (res) => this.transactions = res,
        error: () => alert('Failed to fetch transactions'),
      });
    } else {
      alert('Please login first');
      this.router.navigate(['/login']);
    }
  }
}
