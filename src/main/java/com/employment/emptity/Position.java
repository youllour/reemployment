package com.employment.emptity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Position {
    private Integer positionId;
    private String positionType;
    private String positionName;
    private Integer requiredNum;
    private Integer hiredNum;
    private String positionRequirement;
    private Integer unitId;
    private String status;
    private Unit unit; // 关联的单位对象
}
