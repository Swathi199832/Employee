package org.SpringDemo.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.SpringDemo.dto.EmployeeAndDepartment;
import org.SpringDemo.model.Department;
import org.SpringDemo.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/departments")
@Data
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping("/SaveDepartment")
    public Department saveDepartment(@RequestBody Department department){
        return departmentService.saveDepartment(department);
    }

    @PostMapping("/BulkSave")
    public List<Department> saveBulkDepartments(@RequestBody List<Department> department){
        return departmentService.saveBulkDepartment(department);
    }

    @GetMapping("FetchAllDepartments")
    public List<Department> getDepartments(){
        return departmentService.getAllDepartments();
    }

    @GetMapping("FetchDeptByPagination")
    public Page<Department> fetchByPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "deptName") String sortBy,
            @RequestParam String direction){

        Sort sort=direction.equalsIgnoreCase("desc")?
                Sort.by(sortBy).descending():
                Sort.by(sortBy).ascending();

        Pageable pageable= PageRequest.of(page,size,sort);
        return departmentService.getAllByPagination(pageable);
    }

    @GetMapping("/FetchByDeptName")
    public List<Department> getAllByDeptName(@RequestParam String deptName){
        return departmentService.getAllByDeptName(deptName);
    }

}
