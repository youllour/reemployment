package com.employment.emptity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UnitStaff {
    private Integer userId;
    private String username;
    private String userPassword;
    private String gender;
    private Integer age;
    private Integer unitId;
}
