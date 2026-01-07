package com.employment.emptity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resume {
    private Integer resumeId;
    private Integer jobSeekerId;
    private String jobSeekerName; // 对应求职者用户名
    private String realName;
    private String phoneNumber;
    private String educationLevel;
    private String schoolName;
    private String major;
    private Short graduationYear;
    private String workExperience;
    private String skills;
    private String selfEvaluation;
}
