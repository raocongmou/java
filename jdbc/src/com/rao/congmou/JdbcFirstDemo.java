package com.rao.congmou;

import java.sql.*;

// 我的第一个jdbc程序
public class JdbcFirstDemo {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // 1.加载驱动
        Class.forName("com.mysql.jdbc.Driver"); // 固定写法
        // 2.用户信息和url
        String url = "jdbc:mysql://localhost:3306/jdbcstudy?useUnicode=true&characterEncoding=utf8&useSSl=true";
        String username = "root";
        String password = "123456";
        // 3.链接成功，数据库对象
        Connection connection = DriverManager.getConnection(url, username, password);
        // 4.执行sql的对象
        Statement statement = connection.createStatement();
        // 5.执行sql的对象 去 执行sql
        String sql = "select * from users";
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            System.out.println("id=" + resultSet.getObject("id"));
            System.out.println("id=" + resultSet.getObject("name"));
            System.out.println("id=" + resultSet.getObject("password"));
            System.out.println("id=" + resultSet.getObject("email"));
            System.out.println("id=" + resultSet.getObject("birthday"));
            System.out.println("==============================================");
        }
        // 6.释放连接
        resultSet.close();
        statement.close();
        connection.close();
    }
}
