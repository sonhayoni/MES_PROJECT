package com.mes.project.entity;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.*;

import jakarta.persistence.*;
import java.util.Date;
import java.util.Objects;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
//@DATA를 사용하지않는 이유는 lombok을 사용하여 리소스를 많이 잡아먹기 때문이다.
@Table(name = "WORK_ORDER_MT", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"WROM_NBR"})})

//작업지시 MASTER TABLE
public class WORK_ORDER_MT {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "bigint", name = "WROM_IDX")
    private Long WromIdx;                    //설비현황 INDEX

    @Column(columnDefinition = "varchar(30)", nullable = false, name = "WROM_NBR")
    private String WromNbr;                  //지시번호

    @Column(columnDefinition = "Numeric(12,2) DEFAULT 0", nullable = false, name = "WROM_QTY")
    private Double WromQty;                  //설비가격(구매)

    @Column(columnDefinition = "varchar(100)", name = "WROM_MCH_CD")
    private String WromMchCd;                //설비명

    @Column(columnDefinition = "DATETIME DEFAULT GETDATE()", nullable = false, name = "WROM_REG_DATE")
    private Date WromRegDate;                //등록일시

    @Column(columnDefinition = "varchar(20)", nullable = false, name = "WROM_REG_USER")
    private String WromRegUser;              //등록자

    @Column(columnDefinition = "DATETIME DEFAULT GETDATE()", name = "WROM_MOD_DATE")
    private Date WromModDate;                //변경일시

    @Column(columnDefinition = "varchar(20)", name = "WROM_MOD_USER")
    private String WromModUser;              //변경자



}
