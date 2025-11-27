package com.rao.test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MyJFrame extends JFrame implements ActionListener {
    JButton jButton1 = new JButton("按钮1");
    JButton jButton2 = new JButton("按钮2");
    public MyJFrame() {
        initJFrame();
        createButtons();
        getContentPane().add(jButton1);
        getContentPane().add(jButton2);
        setVisible(true);
    }

    private void createButtons() {
        jButton1.setBounds(0, 0, 100, 50);
        jButton1.addActionListener(this);
        jButton2.setBounds(100, 0, 80, 30);
        jButton2.addActionListener(this);
    }

    private void initJFrame() {
        setSize(600, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setAlwaysOnTop(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("e:" + e.getActionCommand());
        Object button = e.getSource();
        if(button == jButton1) {
            jButton1.setSize(200, 200);
        } else if(button == jButton2) {
            Random random = new Random();
            jButton2.setLocation(random.nextInt(500), random.nextInt(500));
        }
    }
}
