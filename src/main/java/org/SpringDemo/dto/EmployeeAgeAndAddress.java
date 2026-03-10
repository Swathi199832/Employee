package org.SpringDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.SpringDemo.model.Address;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeAgeAndAddress {
    private Integer age;
    private Address address;
}
