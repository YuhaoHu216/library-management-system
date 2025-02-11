package hu.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data//代替getter和setter方法
@NoArgsConstructor//代替空参构造
@AllArgsConstructor//代替全参构造
public class Book {
    private Integer id;
    private String img;
    private String name;
    private String press;
    private LocalDateTime addTime;
    private LocalDateTime updateTime;
}
