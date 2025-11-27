package com.rao.test;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MyJFrame03 extends JFrame implements KeyListener {
    public MyJFrame03() {
        initJFrame();
        this.addKeyListener(this);
        setVisible(true);
    }

    private void initJFrame() {
        setSize(400, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setTitle("键盘事件监听");
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("键盘被按下");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("键盘被释放");
        System.out.println(e);
        int keyCode = e.getKeyCode();
        if (keyCode == 65) {
            System.out.println("您按了A键");
        } else if(keyCode == 66) {
            System.out.println("您按了B键");
        }
    }
}
