package org.SpringDemo.repository;

import org.SpringDemo.model.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends MongoRepository<Department,String> {

    List<Department> findAllByDeptName(String deptName);

    Optional<Department> findByDeptName(String deptName);
}
