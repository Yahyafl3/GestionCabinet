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
  // PATIENT exclu : les patients sont créés par l'assistante, pas via inscription
  form = { username: '', password: '', role: 'ASSISTANTE' };
  error = '';
  success = '';
  loading = false;

  constructor(private authService: AuthService, private router: Router) {}

  register() {
    if (!this.form.username.trim() || !this.form.password.trim()) {
      this.error = 'Nom d\'utilisateur et mot de passe obligatoires.';
      return;
    }
    this.loading = true;
    this.error = '';
    this.success = '';

    this.authService.register(this.form).subscribe({
      next: () => {
        this.success = `Compte ${this.form.role} créé avec succès !`;
        this.loading = false;
        setTimeout(() => this.router.navigate(['/login']), 1500);
      },
      error: (err) => {
        this.loading = false;
        // Afficher le message d'erreur du backend
        if (err?.error?.message) {
          this.error = err.error.message;
        } else if (typeof err?.error === 'string') {
          this.error = err.error;
        } else {
          this.error = 'Erreur lors de la création du compte. Vérifiez que le nom d\'utilisateur n\'existe pas déjà.';
        }
      }
    });
  }
}
