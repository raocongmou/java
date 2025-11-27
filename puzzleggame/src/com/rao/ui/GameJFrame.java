package com.rao.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {
    // 定义一个二维数组
    int[][] arr = new int[4][4];
    int[][] win = new int[][]{
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0},
    };
    int step = 0;
    int x;
    int y;
    String path = "..\\puzzleggame\\image\\animal\\animal2\\";

    // 创建选项卡下面的条目对象
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");

    JMenuItem accountItem = new JMenuItem("公众号");

    public GameJFrame() {
        // 初始化界面
        initJFrame();

        // 初始化菜单
        initJMenuBar();

        // 初始化数据
        initData();

        // 初始化图片
        initImages();

        // 监听键盘操作事件
        this.addKeyListener(this);

        // 显示界面
        setVisible(true);
    }

    private void initStep() {
        JLabel jStep = new JLabel("步数:" + step);
        jStep.setBounds(50, 30, 100, 20);
        this.getContentPane().add(jStep);
        this.getContentPane().repaint();
    }

    private void initData() {
        int[] tempArr = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        // 获取随机数
        Random random = new Random();
        // 打乱数组
        for (int i = 0; i < tempArr.length; i++) {
            int index = random.nextInt(tempArr.length);
            int temp = tempArr[i];
            tempArr[i] = tempArr[index];
            tempArr[index] = temp;
            // if(tempArr[i] == 0) {
            //     x = i / 4;
            //     y = i % 4;
            // }
        }
        // System.out.println(x);
        // System.out.println(y);
        int number = 0;
        // 将打乱的一维数组元素添加到二维数组中来
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (tempArr[number] == 0) {
                    x = i;
                    y = j;
                }
                arr[i][j] = tempArr[number];
                number++;
            }
        }
    }

    private void initImages() {
        // 移除已经出现的图片
        this.getContentPane().removeAll();
        if (victory()) {
            JLabel winImg = new JLabel(new ImageIcon("..\\puzzleggame\\image\\win.png"));
            winImg.setBounds(203, 283, 197, 73);
            this.getContentPane().add(winImg);
        }
        // 步数
        initStep();
        for (int x = 0; x < 4; x++) {
            for (int y = 0; y < 4; y++) {
                int number = arr[x][y];
                JLabel jLabel = new JLabel(new ImageIcon(path + number + ".jpg"));
                jLabel.setBounds(105 * y + 83, x * 105 + 134, 105, 105);
                jLabel.setBorder(new BevelBorder(BevelBorder.LOWERED));
                this.getContentPane().add(jLabel);
            }
        }
        ImageIcon imageIcon = new ImageIcon("..\\puzzleggame\\image\\background.png");
        JLabel jLabel = new JLabel(imageIcon);
        jLabel.setBounds(40, 40, 508, 560);
        this.getContentPane().add(jLabel);
        this.getContentPane().repaint();
    }

    private void initJMenuBar() {
        // 初始化菜单
        JMenuBar jMenuBar = new JMenuBar();

        // 创建菜单上面的两个选项对象(功能、关于我们)
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");

        // 将每一个选项卡下面的条目添加到选项当中
        functionJMenu.add(replayItem);
        functionJMenu.add(reLoginItem);
        functionJMenu.add(closeItem);

        aboutJMenu.add(accountItem);

        // 将菜单里面的两个选项添加到菜单当中
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);

        this.setJMenuBar(jMenuBar);
    }

    private void initJFrame() {
        // 设置界面的宽高
        setSize(603, 680);
        // 设置界面标题
        setTitle("拼图单机版 v1.0");
        // 设置界面置顶
        setAlwaysOnTop(true);
        // 设置界面剧中
        setLocationRelativeTo(null);
        // 设置关闭模式
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // 取消默认的居中放置，只有取消了才会按照XY轴的形式添加组件
        this.setLayout(null);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == 65) {
            System.out.println("A");
            // 把界面中所有的图片全部删除
            this.getContentPane().removeAll();
            // 加载第一张完整的图片
            JLabel all = new JLabel(new ImageIcon(path + "all.jpg"));
            all.setBounds(83, 134, 420, 420);
            this.getContentPane().add(all);
            JLabel background = new JLabel(new ImageIcon("..\\puzzleggame\\image\\background.png"));
            background.setBounds(40, 40, 508, 560);
            this.getContentPane().add(background);
            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(victory()) {
            return;
        }
        int code = e.getKeyCode();
        if (code == 37) {
            System.out.println("左移");
            if (y == 0) {
                return;
            }
            // 交换位置
            arr[x][y] = arr[x][y - 1];
            arr[x][y - 1] = 0;
            y--;
            initImages();
            step++;
        } else if (code == 38) {
            System.out.println("上移");
            if (x == 0) {
                return;
            }
            // 交换位置
            arr[x][y] = arr[x - 1][y];
            arr[x - 1][y] = 0;
            x--;
            initImages();
            step++;
        } else if (code == 39) {
            System.out.println("右移");
            if (y == 3) {
                return;
            }
            arr[x][y] = arr[x][y + 1];
            arr[x][y + 1] = 0;
            y++;
            initImages();
            step++;
        } else if (code == 40) {
            System.out.println("下移");
            if (x == 3) {
                return;
            }
            arr[x][y] = arr[x + 1][y];
            arr[x + 1][y] = 0;
            x++;
            initImages();
            step++;
        } else if (code == 65) {
            initImages();
        } else if (code == 87) {
            System.out.println("W");
            arr = new int[][]{
                    {1, 2, 3, 4},
                    {5, 6, 7, 8},
                    {9, 10, 11, 12},
                    {13, 14, 15, 0},
            };
            initImages();
        }
    }

    // 判断是否胜利
    public boolean victory() {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] != win[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        System.out.println(source);
        if(source == replayItem) {
            System.out.println("重新游戏");
            // 再次打乱二维数组中的数据
            initData();
            // 计步器清零
            step = 0;
            // 重新加载图片
            initImages();
        } else if(source == reLoginItem) {
            System.out.println("重新登录");
            // 关闭当前界面
            this.setVisible(false);
            new LoginJFrame();
        } else if(source == closeItem) {
            System.out.println("关闭游戏");
            // 关闭虚拟机
            System.exit(0);
        } else if(source == accountItem) {
            System.out.println("公众号");
            // 创建一个弹窗对象
            JDialog jDialog = new JDialog();
            // 创建一个管理图片容器的对象
            JLabel jLabel = new JLabel(new ImageIcon("..\\puzzleggame\\image\\about.png"));
            jLabel.setBounds(0, 0, 258, 258);
            jDialog.getContentPane().add(jLabel);
            jDialog.setSize(344, 344);
            jDialog.setAlwaysOnTop(true);
            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);
        }
    }
}
