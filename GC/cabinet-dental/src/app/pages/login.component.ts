import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router'; // ✅ RouterLink ajouté
import { AuthService } from '../core/services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink], // ✅ RouterLink ajouté
  templateUrl: './login.component.html'
})
export class LoginComponent {
  username = '';
  password = '';
  error = '';

  constructor(private authService: AuthService, private router: Router) {}

  login() {
    this.authService.login(this.username, this.password).subscribe({
      next: (res: string) => {
        // Le backend retourne directement le token en string
        const token = res;
        if (token) {
          this.authService.saveToken(token);
          const role = this.authService.getRole();
          this.router.navigate([role === 'PATIENT' ? '/rendezvous' : '/dashboard']);
        } else {
          this.error = 'Token introuvable dans la réponse';
        }
      },
      error: (err) => {
        const backendMsg = typeof err?.error === 'string' ? err.error : '';
        const status = err?.status ? ` (HTTP ${err.status})` : '';
        this.error = backendMsg ? `${backendMsg}${status}` : `Identifiants incorrects${status}`;
      }
    });
  }
}
