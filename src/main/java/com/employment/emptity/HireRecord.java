package com.employment.emptity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HireRecord {
    private Integer hireId;
    private Integer jobSeekerId;
    private String jobSeekerName;  // 求职者昵称
    private Integer positionId;
    private String positionName;   // 职位名称
    private LocalDate hireDate;
}
