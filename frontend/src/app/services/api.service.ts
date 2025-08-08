import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

interface WalletResponse {
  balance: number;
}

@Injectable({
  providedIn: 'root',
})
export class ApiService {
  private baseUrl = 'http://localhost:8080/api';  // your backend base URL

  constructor(private http: HttpClient) {}

  register(username: string, password: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/register`, { username, password });
  }

  // Updated login method to expect plain text response
  login(username: string, password: string): Observable<string> {
    return this.http.post(
      `${this.baseUrl}/login`,
      { username, password },
      { responseType: 'text' }  // Tell Angular to expect plain text
    );
  }

  getWallet(username: string): Observable<WalletResponse> {
    return this.http.get<WalletResponse>(`${this.baseUrl}/wallet/${username}`);
  }

  transfer(sender: string, receiver: string, amount: number): Observable<any> {
    return this.http.post(`${this.baseUrl}/transfer`, { sender, receiver, amount });
  }

  getTransactions(username: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/transactions/${username}`);
  }
}
