package com.rao;

import org.junit.jupiter.api.Test;
import rao.congmou.pojo.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcTest {

    /**
     * JDBC入门
     */
    @Test
    public void testUpdate() throws Exception {
        // 1.注册二驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2.获取数据库链接
        String url = "jdbc:mysql://localhost:3306/web01";
        String username = "root";
        String password = "123456";
        Connection connection = DriverManager.getConnection(url, username, password);

        // 3.获取SQL语句执行对象
        Statement statement = connection.createStatement();

        // 4.执行SQL
        int i = statement.executeUpdate("update user set age = 25 where id = 1");
        System.out.println("SQL执行完毕影响的记录数为:" + i);

        // 5.释放资源
        statement.close();
        connection.close();
    }

    @Test
    public void testSelect() {
        String url = "jdbc:mysql://localhost:3306/web01?useUnicode=true&characterEncoding=utf8";
        String username = "root";
        String password = "123456";

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        List<User> list = new ArrayList<User>();

        try {
            connection = DriverManager.getConnection(url, username, password);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from user where username = ? and password = ?");
            preparedStatement.setString(1, "lvbu");
            preparedStatement.setString(2, "123456");
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getInt("id"));
                user.setAge(resultSet.getInt("age"));
                user.setPassword(resultSet.getString("password"));
                user.setUsername(resultSet.getString("username"));
                user.setName(resultSet.getString("name"));
                list.add(user);
            }
            System.out.println("user" + list);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if(resultSet != null) {
                    resultSet.close();
                }
                if(statement != null) {
                    statement.close();
                }
                if(connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
