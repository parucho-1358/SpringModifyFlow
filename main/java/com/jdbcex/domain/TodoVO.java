package com.jdbcex.domain;

import lombok.*;

import java.time.LocalDate;

@Getter
@Builder
@ToString
@NoArgsConstructor // 매개변수가 없는 생성자  받겠다
@AllArgsConstructor // 매개변수가 몇개든, 어떤 타입이든 다 혀용하는 생성자 받겠다

public class TodoVO {
    private Long tno;

    private String title;

    private LocalDate dueDate;

    private boolean finished;
}
