import { Employee } from "../model/employee";

export class EmployeeResponse {
  code!: string;
  totalRecords!: number;
  employees!: Employee[];
}
