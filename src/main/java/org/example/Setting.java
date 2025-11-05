package org.example;

import javax.swing.*;
import java.awt.*;

public class Setting {
    private JPanel panel1;
    private JButton 返回游戏Button;
    private JSpinner spinner1;
    private JButton 重启游戏Button;
    private JSlider slider1;

    public Setting() {
        if (panel1 == null) $$$setupUI$$$();
    }

    public JPanel getPanel1() {
        return panel1;
    }

    public JButton get返回游戏Button() {
        return 返回游戏Button;
    }

    public JSpinner getSpinner1() {
        return spinner1;
    }

    public JButton get重启游戏Button() {
        return 重启游戏Button;
    }

    public JSlider getSlider1() {
        return slider1;
    }

    private void $$$setupUI$$$() {
        panel1 = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8,8,8,8);

        c.gridx = 0; c.gridy = 0;
        panel1.add(new JLabel("设置Setting"), c);

        c.gridx = 0; c.gridy = 1;
        panel1.add(new JLabel("初始资金"), c);

        c.gridx = 1; c.gridy = 1; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
        spinner1 = new JSpinner();
        panel1.add(spinner1, c);

        c.gridx = 0; c.gridy = 2;
        panel1.add(new JLabel("银行利率"), c);

        c.gridx = 1; c.gridy = 2; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
        slider1 = new JSlider();
        panel1.add(slider1, c);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2; c.fill = GridBagConstraints.NONE; c.weightx = 0;
        重启游戏Button = new JButton("重启游戏");
        panel1.add(重启游戏Button, c);

        c.gridy = 4;
        返回游戏Button = new JButton("返回游戏");
        panel1.add(返回游戏Button, c);
    }
}
