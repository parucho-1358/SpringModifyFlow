package service;

import com.jdbcex.dto.TodoDTO;
import com.jdbcex.service.TodoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class TodoServiceTests {
    private TodoService todoService;

    @BeforeEach
    public void read(){
        todoService = TodoService.INSTANCE;
    }

    @Test
    public void testRegister()throws Exception{

        TodoDTO todoDTO = TodoDTO.builder()
                .title("화이팅~")
                .dueDate(LocalDate.now())
                .build();

        todoService.register(todoDTO);
    }
}
