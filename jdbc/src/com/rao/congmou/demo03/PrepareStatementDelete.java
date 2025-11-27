package com.rao.congmou.demo03;

import com.rao.congmou.demo02.utils.JdbcUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PrepareStatementDelete {
    public static void main(String[] args) {
        Connection connection = null;
        try {
            connection = JdbcUtils.getConnection();
            String sql = "delete from users where id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, 4);
            int result = preparedStatement.executeUpdate();
            if(result > 0) {
                System.out.println("删除成功!");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
