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
@Table(name = "USER_INFO_MT", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"USER_ID"})})

//유저정보 MASTER TABLE
public class USER_INFO_MT {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "bigint", name = "USER_IDX")
    private Long UserIdx;                    //설비현황 INDEX

    @Column(columnDefinition = "varchar(30)", nullable = false, name = "USER_ID")
    private String UserId;

    @Column(columnDefinition = "varchar(30)", nullable = false, name = "USER_NAME")
    private String UserName;

    @Column(columnDefinition = "varchar(100)", nullable = false, name = "USER_PASSWORD")
    private String UserPassword;

    @Column(columnDefinition = "varchar(100)", nullable = false, name = "USER_BDAY")
    private String UserBday;

    @Column(columnDefinition = "varchar(100)", nullable = false, name = "USER_PHONE_NBR")
    private String UserPhoneNbr;

    @Column(columnDefinition = "DATETIME DEFAULT GETDATE()", nullable = false, name = "USER_REG_DATE")
    private Date UserRegDate;                //등록일시

    @Column(columnDefinition = "varchar(20)", nullable = false, name = "USER_REG_USER")
    private String UserRegUser;              //등록자

    @Column(columnDefinition = "DATETIME DEFAULT GETDATE()", name = "USER_MOD_DATE")
    private Date UserModDate;                //변경일시

    @Column(columnDefinition = "varchar(20)", name = "USER_MOD_USER")
    private String UserModUser;              //변경자



}
