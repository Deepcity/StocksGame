package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.*;

public class Root {
    private JTextField rootTextField;
    private JPanel panel1;
    private JTextField financialSimulationSystemTextField;
    private JButton loginButton;
    private JButton registerButton;

    public Root() {
        if (panel1 == null) $$$setupUI$$$();
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("login");
                frame.setResizable(false);
                frame.setContentPane(new Login().getLogin());
                frame.pack();
                frame.setVisible(true);
            }
        });
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Register");
                frame.setResizable(false);
                frame.setContentPane(new Register().getRegister());
                frame.pack();
                frame.setVisible(true);
            }
        });
    }

    public static void main(String[] args) throws SQLException {
        new Mysql();
        JFrame frame = new JFrame("root");
        frame.setResizable(false);
        frame.setContentPane(new Root().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    private void $$$setupUI$$$() {
        panel1 = new JPanel();
        panel1.setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(10,10,10,10);
        rootTextField = new JTextField("理财模拟系统");
        rootTextField.setHorizontalAlignment(JTextField.CENTER);
        panel1.add(rootTextField, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 1; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(10,10,10,10);
        financialSimulationSystemTextField = new JTextField("Financial simulation system");
        financialSimulationSystemTextField.setHorizontalAlignment(JTextField.CENTER);
        panel1.add(financialSimulationSystemTextField, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 2; c.insets = new Insets(10,10,10,10);
        loginButton = new JButton("登录");
        panel1.add(loginButton, c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 2; c.insets = new Insets(10,10,10,10);
        registerButton = new JButton("注册");
        panel1.add(registerButton, c);
    }
}
