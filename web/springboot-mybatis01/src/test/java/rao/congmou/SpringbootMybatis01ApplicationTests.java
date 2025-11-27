package rao.congmou;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rao.congmou.mapper.UserMapper;
import rao.congmou.pojo.User;

import java.util.List;

@SpringBootTest
@Slf4j
class SpringbootMybatis01ApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testFindAll() {
        List<User> allList = userMapper.findAll();
        allList.forEach(System.out::println);
    }

    @Test
    public void testDeleteById() {
        Integer i = userMapper.deleteById(6);
        System.out.println("删除成功!" + i);
    }

    @Test
    public void testInsert() {
        User user = new User();
        user.setUsername("xxn");
        user.setPassword("123456");
        user.setAge(18);
        user.setName("小小鸟");
        int insert = userMapper.insert(user);
        System.out.println("insert" + insert);
    }

    @Test
    public void testUpdate() {
        User user = new User();
        user.setUsername("zhouyu");
        user.setId(7);
        user.setName("周瑜");
        user.setPassword("123456");
        int update = userMapper.update(user);
        System.out.println("update" + update);
    }

    @Test
    public void testFindUserByUsernameAndPassword() {
        User user = userMapper.getUserByUsernameAndPassword("xxn", "123456");
        System.out.println("user" + user);
    }

}
