import { Component } from '@angular/core';
import { ApiService } from '../../services/api.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-transfer',
  templateUrl: './transfer.page.html',
  styleUrls: ['./transfer.page.scss'],
})
export class TransferPage {
  toUser: string = '';
  amount: number;

  constructor(private api: ApiService, private router: Router) {}

  sendMoney() {
    const fromUser = localStorage.getItem('username');
    if (!fromUser) {
      alert('You must be logged in');
      this.router.navigate(['/login']);
      return;
    }

    this.api.transfer(fromUser, this.toUser, this.amount).subscribe({
      next: () => {
        alert('Money sent successfully');
        this.router.navigate(['/home']);
      },
      error: () => alert('Transfer failed'),
    });
  }
}
