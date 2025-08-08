import { Component } from '@angular/core';

@Component({
  selector: 'app-register',
  templateUrl: './register.page.html',
  styleUrls: ['./register.page.scss'],
})
export class RegisterPage {
  username: string = '';
  fullName: string = '';
  password: string = '';

  constructor() { }

  onRegister() {
    console.log('Registering:', this.username, this.fullName, this.password);
    // Add actual registration logic here
  }
}
