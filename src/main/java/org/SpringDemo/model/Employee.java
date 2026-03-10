package org.SpringDemo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jdk.jfr.Name;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "employee_details")
public class Employee extends Date{

    @Id
    private String empId;

    @NotBlank(message="Name required")
    private String empName;

    @Email(message="Invalid Email Format")
    private String emailId;

    @NotNull(message="salary not null")
    @Positive(message = "Salary must be positive")
//    @JsonIgnore
    private long salary;
    private String designation;
    private Integer age;

    @Schema(defaultValue = "false")
    private boolean deleted=false;
    private Address address;

    private String deptId;


//    public void setId(String id) {
//        this.empId=id;
//    }
}
