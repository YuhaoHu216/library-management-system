package hu.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data//代替getter和setter方法
@NoArgsConstructor//代替空参构造
@AllArgsConstructor//代替全参构造
public class Admin {
    private Integer id;
    private String name;
    private String password;
}
