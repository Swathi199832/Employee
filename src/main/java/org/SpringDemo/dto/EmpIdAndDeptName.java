package org.SpringDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class EmpIdAndDeptName {

    private String empID;
    private String deptName;


}
