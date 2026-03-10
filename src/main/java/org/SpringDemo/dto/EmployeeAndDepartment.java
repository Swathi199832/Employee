package org.SpringDemo.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.SpringDemo.model.Department;
import org.SpringDemo.model.Employee;

import java.util.List;

@Data
@RequiredArgsConstructor
public class EmployeeAndDepartment {

    private List<Employee> employees;
    private List<Department> departments;
}
