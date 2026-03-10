package org.SpringDemo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.SpringDemo.model.Address;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HideSalary {

    @Id
    private String empId;

    @NotBlank(message="Name required")
    private String empName;

    @Email(message="Invalid Email Format")
    private String emailId;
    private String designation;
    private Integer age;

    @Schema(defaultValue = "false")
    private boolean deleted=false;
    private Address address;

}
