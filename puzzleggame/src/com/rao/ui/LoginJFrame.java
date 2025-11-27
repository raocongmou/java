package com.rao.ui;

import javax.swing.*;

public class LoginJFrame extends JFrame {
    public LoginJFrame() {
        setSize(488, 430);
        // 设置界面标题
        setTitle("拼图 登录");
        // 设置界面置顶
        setAlwaysOnTop(true);
        // 设置界面剧中
        setLocationRelativeTo(null);
        // 设置关闭模式
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
