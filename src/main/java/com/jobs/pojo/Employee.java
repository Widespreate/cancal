package com.jobs.pojo;

import lombok.Data;

//注意：
//这里的属性名称，需要与数据库表中的字段名称，保持一致
@Data
public class Employee {

    private Long e_id;

    private String e_name;

    private Integer e_age;

}
