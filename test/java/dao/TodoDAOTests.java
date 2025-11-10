package dao;

import com.jdbcex.dao.TodoDAO;
import com.jdbcex.domain.TodoVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

public class TodoDAOTests {

    private TodoDAO todoDAO;

    @BeforeEach
    public void ready(){
        todoDAO = new TodoDAO();
    }

    @Test
    public void testTime() throws Exception{
        System.out.println(todoDAO.getTime());
    }

    @Test
    public  void testInsert() throws Exception{
        TodoVO todoVO = TodoVO.builder()
                .title("Sample Title..")
                .dueDate(LocalDate.of(2025,12,31))
                .build();

        todoDAO.insert(todoVO);

    }

    @Test
    public void testList() throws Exception{

        List<TodoVO> list = todoDAO.selectAll();
        list.forEach(vo -> System.out.println(vo));

    }

    @Test
    public void testSelectOne() throws Exception{

        Long tno = 1L; // 반드시 존재하는 번호로 이용

        TodoVO vo = todoDAO.selectOne(tno);

        System.out.println(vo);
    }

    @Test
    public void testUpdateOne() throws Exception{
        TodoVO todoVO = TodoVO.builder()
                .tno(2L)
                .title("Sample Title..,")
                .dueDate(LocalDate.of(2024,12,31))
                .finished(true)
                .build();

        todoDAO.updateOne(todoVO);
        todoDAO.deleteOne(1L);
    }
}
