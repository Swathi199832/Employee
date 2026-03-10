package org.SpringDemo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.SpringDemo.dto.*;
import org.SpringDemo.model.Address1;
import org.SpringDemo.model.Employee;
import org.SpringDemo.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController{

    private final EmployeeService service;

    @PostMapping
    public Employee createEmployee(@Valid @RequestBody Employee employee){
        return service.saveEmployee(employee);
    }

//    @PostMapping
//    public List<Employee> createEmployees(
//            @RequestBody
//            @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
//            List<Employee> employees) {
//        return service.saveEmployees(employees);
//    }


    @PostMapping("/bulk")
    public List<Employee> createEmployees(@RequestBody List<Employee> employees) {
        return service.saveEmployees(employees);
    }

    @PostMapping("SaveOrUpdate")
    public Employee saveOrUpdate(@RequestBody Employee employee) {
        return service.saveOrUpdateEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable String id) {
        return service.getEmployeeById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @GetMapping("/empName")
    public List<String> getAllEmployeeNames() {

        return service.getAllEmployeeNames();
    }

    @GetMapping("/names-salary")
    public List<EmployeeNamesAndSalary> getAllEmployeeNamesandSalary() {

        return service.getEmployeeNamesAndSalaries();
    }


    @GetMapping("/empSalary>10000")
    public List<String> getAllEmployeeNamesSalaryGreater() {

        return service.getAllEmployeeNamesSalaryGreater();
    }

    @GetMapping("/empSalaryGreater/{amount}")
    public List<EmployeeNamesAndSalary> getAllEmployeeNamesSalaryGreater(@PathVariable long amount) {

        return service.getAllEmployeeNamesSalaryGreaterByAmount(amount);
    }

    @PostMapping("salaryIncrementIT")
    public List<Employee> getAllEmployeesIT(@RequestParam int percentage){
        return service.getAllEmployeesIT(percentage);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable String id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    @DeleteMapping("/bulk")
    public String deleteEmployeesById(@RequestBody List<String> id){
        return service.deleteEmployeesById(id);
    }

    //Pagination
    @PutMapping("/{id}")
    public Employee updateEmployee(@Valid @PathVariable String id,
                                   @Valid @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }

    @PutMapping("/save")
    public Employee updateSaveEmployee(@RequestBody Employee employee) {
        return service.saveUpdateEmployee(employee);
    }

    @GetMapping("/page")
    public Page<Employee> getEmployeesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "empName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return service.getAllEmployeesWithPagination(pageable);
    }

    //Partial match with empName
    @GetMapping("/Match")
    public List<Employee> partialMatchEmpName(@RequestParam String s) {
        return service.getAllEmployeesPartialMatch(s);
    }

    @PostMapping("/Email")
    public Employee checkEmailFormat(@Valid @RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }

    @GetMapping("/Top3HighestPaid")
    public List<Employee> highestPaidEmployees(){
        return service.getAllEmployeesHighestPaid();
    }

    @PostMapping("/Search")
    public List<Employee> searchByDistrictMandalPinCode(@RequestBody Address1 address1){
        return service.getAllEmployees(address1);
    }

    @PostMapping("/SearchDistrictMandal")
    public List<Employee> searchByDistrictMandal(@RequestParam String district,String mandal){
        return service.getAllEmployeesDistrictMandal(district,mandal);
    }

    @PostMapping("/SearchDistrictPinCode")
    public List<Employee> searchByDistrictPincode(@RequestParam String district,long pinCode){
        return service.getAllEmployeesDistrictPinCode(district,pinCode);
    }

    @PostMapping("/SearchMandalPinCode")
    public List<Employee> searchByMandalPincode(@RequestParam String mandal,long pinCode){
        return service.getAllEmployeesMandalPinCode(mandal,pinCode);
    }

//    @GetMapping("/Pagination")
//    public List<Employee> searchByPagination(
//            @RequestParam(defaultValue = "0") int page
//            @RequestParam(defaultValue = "20") int size){
//        return service.getAllByPagination(page,size);
//    }

    @GetMapping("/pagination")
    public Page<Employee> allEmployeesByPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        return service.getAllEmployeesByPagination(page, size);
    }

    @GetMapping("/name-emailId")
    public List<EmployeeNamesAndEmailId> getAllEmployeeNamesAndEmailId(){
        return service.getEmployeeNamesAndEmailId();
    }

    @GetMapping("/name-Salary")
    public List<EmployeeNamesAndSalary> getAllEmployeeNamesAndSalary(){
        return service.getEmployeeNamesAndSalary();
    }

    @PostMapping("/AddEmployee")
    public Employee addEmployee(@RequestBody Employee employee){
        try{
            if(employee.getEmpName()==null || employee.getEmpName().isEmpty())
                throw new IllegalArgumentException("Invalid EmpName");
            if(employee.getEmailId()==null || !employee.getEmailId().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))
                throw new IllegalArgumentException("Invalid Email Format");
            if(employee.getSalary()<=0)
                throw new IllegalArgumentException("Salary must be positive");
       }
        catch (IllegalArgumentException e){
            throw e;
        }
        return service.saveEmployee(employee);
    }

    @PostMapping("/AddEmployeeUsingResponseEntity")
    public ResponseEntity<?> addEmployeeResponseEntity(@RequestBody Employee employee) {

        if (employee.getEmpName() == null || employee.getEmpName().trim().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Employee Name is required");
        }

        if (employee.getEmailId() == null ||
                !employee.getEmailId().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return ResponseEntity
                    .badRequest()
                    .body("Invalid Email Format");
        }

        if (employee.getSalary() <= 0) {
            return ResponseEntity
                    .badRequest()
                    .body("Salary must be positive");
        }

        Employee savedEmployee = service.saveEmployee(employee);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedEmployee);
    }

    @PutMapping("/ValidateEmpId")
    public Employee validateEmpIdExists(@RequestParam String id,@RequestBody Employee employee){
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID is required");
        }
        return service.validateEmpId(id,employee);
    }

    @DeleteMapping("/SoftDelete")
    public String softDelete(@RequestParam String id){
        service.softDeleteEmployee(id);
       return "Soft Deleted Employee Successfully";
    }

    @PutMapping("/UpdateSelectedFields")
    public String updateSelectedFields(@RequestParam String id,@RequestBody EmployeeAgeAndAddress employeeAgeAndAddress){
        service.updateSelectedFields(id,employeeAgeAndAddress);
        return "Updated Selected fields successfully";
    }

    @GetMapping("/HideSalary")
    public List<HideSalary> hidesalary(){
        return service.getHideSalary();
    }

    @GetMapping("GetEmpNameAndSalaryById")
    public EmployeeNamesAndSalary employeeNamesAndSalary(String id){
        return service.getEmpNameAndSalaryById(id);
    }

    @PostMapping("CheckForEmaildExists")
    public void emailExistence(@RequestBody Employee employee){
        service.CheckEmailExistence(employee);
    }

    @PatchMapping("/OnlySalaryFieldUpdate")
    public void onlySalaryUpdate(@RequestParam String id,long salary){
        service.getUpdatedSalary(id,salary);
    }

    @GetMapping("/FetchAllEmployeeByDeptName")
    public List<Employee> getAllEmployeesByDeptName(@RequestParam String deptName){
        return service.getAllEmployeesByDeptName(deptName);
    }

    @GetMapping("GetAllEmployeesAndDepartment")
    public EmployeeAndDepartment getAllData() {
        return service.getAllData();
    }

    @GetMapping("/GetEmployeeswithDeptId")
    public List<Employee> getAllEmployeesWithDeptID(){
        return service.getAllEmployeesWithDeptId();
    }

    @GetMapping("/GetOnlyEmpIdAndDeptName")
    public List<EmpIdAndDeptName> getAllEmployeesAndDeptName(){
        return service.getAllEmployeeIdAndDeptName();
    }

    @GetMapping("/getAllEmpFromDept{DeptName}")
    public List<Employee> getAllEmpFromDept(@PathVariable String DeptName){
        return service.getAllEmpFromDept(DeptName);
    }
}