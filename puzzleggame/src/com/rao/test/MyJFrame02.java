package com.rao.test;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MyJFrame02 extends JFrame implements MouseListener {
    public MyJFrame02 () {
        initJFrame();
        JButton jButton = new JButton("鼠标事件监听");
        jButton.setSize(100, 50);
        jButton.addMouseListener(this);
        getContentPane().add(jButton);
        setVisible(true);
    }

    private void initJFrame() {
        setSize(603, 688);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setTitle("鼠标事件监听");
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("鼠标点击");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("鼠标按下");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("鼠标释放");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("鼠标进入");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("鼠标移出");
    }
}
