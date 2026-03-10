package org.SpringDemo.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.SpringDemo.model.Department;
import org.SpringDemo.repository.DepartmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@Data
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public Department saveDepartment(@RequestBody Department department){
        return departmentRepository.save(department);
    }

    public List<Department> saveBulkDepartment(@RequestBody List<Department> department) {
        return departmentRepository.saveAll(department);
    }


    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Page<Department> getAllByPagination(Pageable pageable) {
        return departmentRepository.findAll(pageable);
    }

    public List<Department> getAllByDeptName(String deptName) {
        return departmentRepository.findAllByDeptName(deptName);
    }
}
