package com.employment.emptity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Publish {
    private Integer userId;
    private Integer positionId;
    private LocalDateTime publishTime;
    
    // 添加用于显示的字段
    private String userName;
    private String positionName;
}