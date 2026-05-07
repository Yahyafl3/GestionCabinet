import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../core/services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.component.html'
})
export class RegisterComponent {
  form = { username: '', password: '', role: 'PATIENT' };
  error = '';
  success = '';

  constructor(private authService: AuthService, private router: Router) {}

  register() {
    this.authService.register(this.form).subscribe({
      next: () => {
        this.success = 'Compte créé avec succès !';
        setTimeout(() => this.router.navigate(['/login']), 1500);
      },
      error: () => this.error = 'Erreur lors de la création du compte'
    });
  }
}
