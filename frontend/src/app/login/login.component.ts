import { Component, OnInit } from '@angular/core';

import { Router } from '@angular/router';
import { AuthServiceService } from '../auth-service.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

loginForm!: FormGroup;
  submitted = false;

  constructor(
    private fb: FormBuilder,
    private authService: AuthServiceService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loginForm = this.fb.group({
      username: ['', Validators.required],
      password: ['', Validators.required]
    });
  }

 onSubmit(event: Event): void {
  event.preventDefault();
  this.submitted = true;

  console.log("Login form submitted:", this.loginForm.value);
  if (this.loginForm.invalid) return;

  this.authService.login(this.loginForm.value).subscribe({
    next: res => {
      localStorage.setItem('jwtToken', res.token);
     
      // redirect to employees page
      this.router.navigate(['/employees']);
    },
    error: err => console.log("Login failed", err)
  });
}

}

