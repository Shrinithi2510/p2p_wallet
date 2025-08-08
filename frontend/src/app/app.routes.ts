import { Routes } from '@angular/router';
import { LoginPage } from './pages/login/login.page';

export const routes: Routes = [
  // {
  //   path: '',
  //   loadChildren: () => import('./tabs/tabs.routes').then((m) => m.routes),
  // },
    { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginPage
    
   },
];
