package org.example;

import org.example.pojo.Account;
import org.example.pojo.GameData;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class Login {
    private JPanel loginpenal;
    private JTextField 登录TextField;
    private JTextField 请输入您的账号和密码TextField;
    private JPasswordField passwordField1;
    private JPanel login;
    private JTextField textField1;
    private JButton 登录Button;
    public Login() {
        if (login == null) $$$setupUI$$$();
        登录Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = textField1.getText();
                String password = passwordField1.getText();
                Account in = new Account(username,password);
                try {
                    if(DMLJavamysql.checkINFO(in)){
                        JOptionPane.showMessageDialog(login, "登录成功。。。");

                        /**
                         * 从登录数据到游戏数据的转换
                         * */

                        GameData user = DMLJavamysql.getGamedata(username);

                        Window[] windows = Window.getWindows();
                        for (Window window : windows) {
                            if (window instanceof JFrame) {
                                window.dispose();
                            }
                        }

                        /**
                         * HOME界面从这里开始
                         * */
                        JFrame frame = new JFrame("HOME");
                        frame.setContentPane(new HOME(new GameData()).getHOME());
                        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        frame.pack();
                        frame.setVisible(true);


                    }else {
                        JOptionPane.showMessageDialog(loginpenal, "账号或密码错误");
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    public JPanel getLogin() {
        return login;
    }

    public JPanel getLoginpanel() {
        return loginpenal;
    }

    public void setLoginpanel(JPanel loginpanel) {
        this.loginpenal = loginpanel;
    }

    public JTextField get登录TextField() {
        return 登录TextField;
    }

    public void set登录TextField(JTextField 登录TextField) {
        this.登录TextField = 登录TextField;
    }

    public JTextField get请输入您的账号和密码TextField() {
        return 请输入您的账号和密码TextField;
    }

    public void set请输入您的账号和密码TextField(JTextField 请输入您的账号和密码TextField) {
        this.请输入您的账号和密码TextField = 请输入您的账号和密码TextField;
    }

    public JPasswordField getPasswordField1() {
        return passwordField1;
    }
    public void setPasswordField1(JPasswordField passwordField1) {
        this.passwordField1 = passwordField1;
    }

    private void $$$setupUI$$$() {
        login = new JPanel(new BorderLayout());
        loginpenal = new JPanel();
        loginpenal.setLayout(new GridBagLayout());
        login.add(loginpenal, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        登录TextField = new JTextField("登录");
        登录TextField.setHorizontalAlignment(JTextField.CENTER);
        登录TextField.setEditable(false);
        loginpenal.add(登录TextField, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 1; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        请输入您的账号和密码TextField = new JTextField("请输入您的账号和密码");
        请输入您的账号和密码TextField.setHorizontalAlignment(JTextField.CENTER);
        请输入您的账号和密码TextField.setEditable(false);
        loginpenal.add(请输入您的账号和密码TextField, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 2; c.insets = new Insets(8,8,8,8);
        loginpenal.add(new JLabel("账号"), c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 2; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        textField1 = new JTextField();
        loginpenal.add(textField1, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 3; c.insets = new Insets(8,8,8,8);
        loginpenal.add(new JLabel("密码"), c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 3; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        passwordField1 = new JPasswordField();
        loginpenal.add(passwordField1, c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 4; c.insets = new Insets(8,8,8,8);
        登录Button = new JButton("登录");
        loginpenal.add(登录Button, c);
    }
}
