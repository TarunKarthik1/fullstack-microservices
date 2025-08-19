import { Component } from '@angular/core';
import { EmployeeService } from '../employee.service';
import { Employee } from '../employee';
import { Router } from '@angular/router';

@Component({
  selector: 'app-create-employee',
  templateUrl: './create-employee.component.html',
  styleUrls: ['./create-employee.component.css']
})
export class CreateEmployeeComponent {
 constructor(private employeeService: EmployeeService, private router : Router){}

employee:Employee=new Employee();
  onSubmit(){
 
this.employeeService.createEmployee(this.employee).subscribe(data=>{
 console.log(data);
},error=>console.log(error));
this.router.navigate(['/employees']);
  }
}
