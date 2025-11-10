package com.jdbcex.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

    @Builder
    @Data // getter,setter,toString
    @NoArgsConstructor // 매개변수가 없는 생성자  받겠다
    @AllArgsConstructor // 매개변수가 몇개든, 어떤 타입이든 다 혀용하는 생성자 받겠다

    public class TodoDTO{

        private Long tno;

        private String title;

        private LocalDate dueDate;

        private boolean finished;

    }

