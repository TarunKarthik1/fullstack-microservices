import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AuthServiceService } from '../auth-service.service';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent implements OnInit{
   registerForm!: FormGroup;
  submitted = false; 
constructor(private fb:FormBuilder,private router: Router, private authService: AuthServiceService){

}
  ngOnInit(): void {
    this.registerForm = this.fb.group({
      username: ['', Validators.required],
     
      password: ['', Validators.required]
    });
  }


 onSubmit() {
  this.authService.register(this.registerForm.value).subscribe({
    next: () => this.router.navigate(['/login']),
    error: err => console.log("Registration failed")
  });

}
}
