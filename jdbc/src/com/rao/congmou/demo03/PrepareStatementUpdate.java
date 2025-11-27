package com.rao.congmou.demo03;

import com.rao.congmou.demo02.utils.JdbcUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PrepareStatementUpdate {
    public static void main(String[] args) {
        Connection connection = null;
        try {
            connection = JdbcUtils.getConnection();
            String sql = "update users set name=? where id=?";
            PreparedStatement preSt = connection.prepareStatement(sql);
            preSt.setString(1, "rao");
            preSt.setInt(2, 1);
            int result = preSt.executeUpdate();
            if (result > 0) {
                System.out.println("更新成功!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
