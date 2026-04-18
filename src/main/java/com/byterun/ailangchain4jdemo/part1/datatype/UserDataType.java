package com.byterun.ailangchain4jdemo.part1.datatype;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

@Data
public class UserDataType {
    @Description("用户姓名")
    private String name;
    @Description("用户年龄")
    private int age;
    @Description("用户职业")
    private String job;
}
