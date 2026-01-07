package com.employment.emptity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bill {
    private Integer billId;
    private String billType;
    private String billObject;
    private String objectId;
    private String paymentStatus;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private LocalDate generateDate;
    // 关联对象的详细信息
    private String objectName; // 关联对象的名称
    private String objectInfo; // 关联对象的其他信息
}
