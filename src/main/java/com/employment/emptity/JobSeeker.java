package com.employment.emptity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobSeeker {
    private Integer userId;
    private String userName;
    private String userPassword;
    private String gender;
    private String age;
    private String address;
    private String jobStatus;
}
