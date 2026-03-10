package org.SpringDemo.repository;

import jakarta.validation.constraints.Email;
import org.SpringDemo.dto.EmployeeNamesAndEmailId;
import org.SpringDemo.dto.EmployeeNamesAndSalary;
import org.SpringDemo.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String>{

    List<EmployeeNamesAndSalary> findAllBy();

    List<EmployeeNamesAndEmailId> findAllEmpNamesAndEmailIdBy();

    List<EmployeeNamesAndSalary> findBySalaryGreaterThan(long amount);

    List<Employee> findByEmpNameLike(String s);

    List<Employee> findByDesignation(String designation);

    List<Employee> findTop3ByOrderBySalaryDesc();

    List<Employee> findByAddressDistrictAndAddressMandal(String district, String mandal);

    List<Employee> findByAddressDistrictAndAddressPinCode(String district, long pinCode);

    List<Employee> findByAddressMandalAndAddressPinCode(String mandal, long pinCode);

    List<Employee> findByAddressDistrictAndAddressPinCodeAndAddressMandal(String district, long pinCode, String mandal);

    List<EmployeeNamesAndSalary> findAllEmpNamesAndSalariesBy();

    Employee findAllEmailIdBy();

    boolean existsByEmailId(@Email(message="Invalid Email Format") String emailId);

    List<Employee> findByDeptId(String deptId);

//    EmployeeNamesAndSalary findEmpNameAndSalaryBy(String id);

//    Optional<Object> findAll(String id);

}
