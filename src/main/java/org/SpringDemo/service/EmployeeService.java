package org.SpringDemo.service;

import jakarta.validation.Valid;
import org.SpringDemo.dto.*;
import org.SpringDemo.model.Address;
import org.SpringDemo.model.Address1;
import org.SpringDemo.model.Department;
import org.SpringDemo.model.Employee;
import org.SpringDemo.repository.DepartmentRepository;
import org.SpringDemo.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;


@Service
    public class EmployeeService{

    private final EmployeeRepository repository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository repository, DepartmentRepository departmentRepository) {
        this.repository = repository;
        this.departmentRepository = departmentRepository;
    }

    // Post
    public Employee saveEmployee(Employee employee) {
//        if(employee.getEmpName()==null)
//                throw new RuntimeException("EmpName Required");
//        if(employee.getSalary()<0)
//            throw new RuntimeException("Salary must be 0 or Positive");
//        employee.setCreatedDate(String.valueOf(LocalDateTime.now()));
        return repository.save(employee);
    }

    //Post
    public List<Employee> saveEmployees(List<Employee> employees) {

        return repository.saveAll(employees);
    }

    //GetAll
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    //Get By Id
    public Optional<Employee> getEmployeeById(String id) {

        return repository.findById(id);
    }

    //Get All Names
    public List<String> getAllEmployeeNames() {
        List<Employee> employees = repository.findAll();
        return employees.stream()
                .map(Employee::getEmpName)
                .collect(Collectors.toList());
    }

    //Get all names and salary
//    public List<List<String> getAllEmployeeNamesandSalary() {
//        List<Employee> employees = repository.findAll();
//        return employees.stream()
//                .map(emp -> List.of(emp.getEmpName(), emp.getSalary()))
//                .collect(Collectors.toList());
//    }

    public List<EmployeeNamesAndSalary> getEmployeeNamesAndSalaries() {
        return repository.findAllBy();
    }

    //Get all names whose salary greater than 10000
    public List<String> getAllEmployeeNamesSalaryGreater() {
        return repository.findAll()
                .stream()
                .filter(employee -> employee.getSalary() > 10000)  // keep only high salary
                .map(Employee::getEmpName)                            // extract name of each employee
                .collect(Collectors.toList());                     // collect as List<String>
    }


    //Get all names whose salary greater than entered amount
    public List<EmployeeNamesAndSalary> getAllEmployeeNamesSalaryGreaterByAmount(long amount) {
        return repository.findBySalaryGreaterThan(amount);
    }

    //Increase salary by 10% for all employees in “IT”
    public List<Employee> getAllEmployeesIT(int percentage) {

        List<Employee> employees = repository.findByDesignation("IT");

        employees.forEach(emp ->
                emp.setSalary((long)(emp.getSalary() * (1 + percentage / 100.0)))
        );

        return repository.saveAll(employees);
    }


    //Delete
    public void deleteEmployee(String id) {
        repository.deleteById(id);
    }

    //Delete By ID
    public String deleteEmployeesById(List<String> id){
       repository.deleteAllById(id);
       return "Employees deleted successfully";
    }

//Update
//    public Employee updateEmployee(String id, Employee employee){
//        Optional<Employee> employee1=repository.findById(id);
//        Employee emp= employee1.get();
//        emp.setAddress(employee.getAddress());
//        emp.setSalary(employee.getSalary());
//        emp.setEmpName(employee.getEmpName());
//        emp.setDesignation(employee.getDesignation());
//        emp.setEmailId(employee.getEmailId());
//        emp.setSalary(employee.getSalary());
//            return repository.save(emp);
//
//    }

    //saveOrUpdate
    public Employee saveOrUpdateEmployee(Employee employee) {
        if (employee.getEmpId() != null) {
            // Update case
            Optional<Employee> existing = repository.findById(employee.getEmpId());

            if (existing.isPresent()) {
                Employee emp = existing.get();

                emp.setEmpName(employee.getEmpName());
                emp.setEmailId(employee.getEmailId());
                emp.setSalary(employee.getSalary());

                return repository.save(emp);
            }
        }

        // Insert case
        return repository.save(employee);
    }


    //Update
    public Employee updateEmployee(String id, Employee employee) {
        employee.setEmpId(id);
        employee.setUpdatedDate(String.valueOf(LocalDateTime.now()));
        return repository.save(employee);
    }

    //Pagination
    public Page<Employee> getAllEmployeesWithPagination(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public List<Employee> getAllEmployeesPartialMatch(String s){

        return repository.findByEmpNameLike(s);
    }

    public List<Employee> getAllEmployeesHighestPaid(){
        return repository.findTop3ByOrderBySalaryDesc();
    }

    public Employee saveUpdateEmployee(@RequestBody Employee employee){

        return repository.save(employee);
    }

    public List<Employee> getAllEmployees(@RequestBody Address1 address1) {
        return repository.findByAddressDistrictAndAddressPinCodeAndAddressMandal(
                address1.getDistrict(),
                address1.getPinCode(),
                address1.getMandal()
        );
     }
//        List<Employee> employees=repository.findAll();
//        return employees.stream()
//                .filter(emp -> emp.getAddress().getDistrict().equals(address1.getDistrict())
//                        &&
//                        emp.getAddress().getMandal().equals(address1.getMandal())
//                        &&
//                        emp.getAddress().getPinCode()==address1.getPincode())
//                .toList();


    public List<Employee> getAllEmployeesDistrictMandal(@RequestParam String district,String mandal){
        return repository.findByAddressDistrictAndAddressMandal(district,mandal);
    }

    public List<Employee> getAllEmployeesDistrictPinCode(String district, long pinCode) {
        return repository.findByAddressDistrictAndAddressPinCode(district,pinCode);

    }

    public List<Employee> getAllEmployeesMandalPinCode(String mandal, long pinCode) {
        return repository.findByAddressMandalAndAddressPinCode(mandal,pinCode);

    }

    public Page<Employee> getAllEmployeesByPagination(int page, int size) {
        Pageable pageable= PageRequest.of(page,size);
        return repository.findAll(pageable);
    }

//    public List<EmployeeNamesAndEmailId> getEmployeeNamesAndEmailId() {
//        return repository.findAllByEmpNameAndEmailId();
//    }

    public Employee savedEmployee(Employee employee){
        return repository.save(employee);
    }

    public Employee validateEmpId(String id, Employee employee) {
       Employee existingEmployee = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

            existingEmployee.setEmpName(employee.getEmpName());
            existingEmployee.setEmailId(employee.getEmailId());
            existingEmployee.setSalary(employee.getSalary());


            return repository.save(existingEmployee);
        }

    public void softDeleteEmployee(String id) {
        Employee employee=repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));
        employee.setDeleted(true);
        repository.save(employee);
    }

    public void updateSelectedFields(String id, EmployeeAgeAndAddress employeeAgeAndAddress) {
        if(id!=null) {
            Employee employee = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Employee Not Found"));
            employee.setAge(employeeAgeAndAddress.getAge());
            employee.setAddress(employeeAgeAndAddress.getAddress());
            repository.save(employee);

        }
    }

    public List<EmployeeNamesAndEmailId> getEmployeeNamesAndEmailId() {
        return repository.findAllEmpNamesAndEmailIdBy();
    }


    public EmployeeNamesAndSalary getEmpNameAndSalaryById(String id) {
        Employee employee=repository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee Not Found"));
        return new EmployeeNamesAndSalary(employee.getEmpName(),employee.getSalary());
    }

    public List<HideSalary> getHideSalary() {
        return repository.findAll().stream()
                .map(employee->new HideSalary(employee.getEmpId(),
                        employee.getEmpName(),
                        employee.getEmailId(),
                        employee.getDesignation(),
                        employee.getAge(),
                        employee.isDeleted(),
                        employee.getAddress())).toList();
    }

    public List<EmployeeNamesAndSalary> getEmployeeNamesAndSalary() {
        return repository.findAllEmpNamesAndSalariesBy();
    }

    //Email Existence While Saving
    public void CheckEmailExistence(Employee employee) {
        if(repository.existsByEmailId(employee.getEmailId())){
            throw new RuntimeException("Email already Exists");
        }
        repository.save(employee);
    }

    public void getUpdatedSalary(String id,long salary) {
        Employee employee=repository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee Doesn't Exist"));
        employee.setSalary(salary);
        repository.save(employee);
    }

    public List<Employee> getAllEmployeesByDeptName(String deptName) {
        Department department=departmentRepository
                .findByDeptName(deptName)
                .orElseThrow(()-> new RuntimeException("Dept Not Found"));
        return repository.findByDeptId(department.getDeptId());
    }

    public EmployeeAndDepartment getAllData() {
        EmployeeAndDepartment response=new EmployeeAndDepartment();
        response.setEmployees(repository.findAll());
        response.setDepartments(departmentRepository.findAll());
        return response;
    }

    public List<Employee> getAllEmployeesWithDeptId() {
        List<Department> departments=departmentRepository.findAll();
        Set<String> Ids=departments.stream()
                .map(Department::getDeptId)
                .collect(Collectors.toSet());

        return repository.findAll()
                .stream()
                .filter(employee -> Ids.contains(employee.getDeptId()))
                .toList();
    }

    public List<EmpIdAndDeptName> getAllEmployeeIdAndDeptName() {
        List<Employee> employees = repository.findAll();

        return employees.stream()
                .map(emp -> {

                    Department dept = departmentRepository
                            .findById(emp.getDeptId())
                            .orElse(null);

                    String deptName = (dept != null) ? dept.getDeptName() : "No Department";

                    return new EmpIdAndDeptName(emp.getEmpId(), deptName);
                })
                .toList();
    }


    public List<Employee> getAllEmpFromDept(String deptName) {
        Department department=departmentRepository.findByDeptName(deptName)
                .orElseThrow(()-> new RuntimeException("Dept Not Found"));
        return repository.findByDeptId(department.getDeptId());
    }


}

