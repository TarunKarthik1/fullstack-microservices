import { Component, OnInit } from '@angular/core';
import { Employee } from '../employee';
import { ActivatedRoute, Router } from '@angular/router';
import { EmployeeService } from '../employee.service';

@Component({
  selector: 'app-employee-details',
  templateUrl: './employee-details.component.html',
  styleUrls: ['./employee-details.component.css']
})
export class EmployeeDetailsComponent implements OnInit {

  employee: Employee;
   id:number;

  constructor(private route:ActivatedRoute, private employeeservice:EmployeeService){}
  ngOnInit(): void {
    this.id= this.route.snapshot.params['id'];
    this.employee= new Employee();
   this.employeeservice.getEmployeeById(this.id).subscribe( data=> {this.employee=data;}
   );
  }


 
 


}
