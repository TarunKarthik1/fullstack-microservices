import { Component, OnInit } from '@angular/core';
import { Employee } from '../employee';
import { Router } from '@angular/router';
import { EmployeeService } from '../employee.service';
import { AuthServiceService } from '../auth-service.service';

@Component({
  selector: 'app-employee-list',
  templateUrl: './employee-list.component.html',
  styleUrls: ['./employee-list.component.css']
})
export class EmployeeListComponent  implements OnInit{
  constructor(private router: Router, private employeeService: EmployeeService, private authService: AuthServiceService){

  }
  ngOnInit(): void {
    this.getEmployees();
  }
 employees: Employee[];
getEmployees(){
  this.employeeService.getEmployees().subscribe(data=>{this.employees=data})
}

updateEmployee(id:number){
this.router.navigate(['/update-employee',id]);
}
deleteEmployeeById(id:number){
  this.employeeService.deleteEmployee(id).subscribe(data=>{console.log(data); this.getEmployees()});}

getEmployeeById(id:number){
  this.router.navigate(['/employee',id]);
}
logout() {
  this.authService.logout();
  this.router.navigate(['/login']);
}
}



