package org.example;

import org.example.pojo.Account;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class Register {
    private JPanel registerPenal;
    private JTextField 注册TextField;
    private JTextField 请输入您的账号和密码TextField;
    private JPasswordField passwordField1;
    private JPasswordField passwordField2;
    private JTextField textField1;
    private JButton 注册Button;
    private JPanel Register;

    public Register() {
        if (Register == null) $$$setupUI$$$();
        注册Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = textField1.getText();
                String password = passwordField1.getText();
                String cpassword = passwordField2.getText();
                Account in = new Account(username,password);

                if(username.isEmpty()){
                    JOptionPane.showMessageDialog(Register,"账号不能为空");
                    return ;
                }

                try {
                    if(DMLJavamysql.checkID(in))
                    {
                        JOptionPane.showMessageDialog(Register, "该用户名已被占用");
                        return ;
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

                if(!password.equals(cpassword)) {
                    JOptionPane.showMessageDialog(Register,"两次密码不一致");
                }else
                {

                    try {
                        DMLJavamysql.insertINFO(in);
                    } catch (SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                    JOptionPane.showMessageDialog(Register, "注册成功");
                }
            }
        });
    }

    public JPanel getRegisterPenal() {
        return registerPenal;
    }

    public JTextField get注册TextField() {
        return 注册TextField;
    }

    public JTextField get请输入您的账号和密码TextField() {
        return 请输入您的账号和密码TextField;
    }

    public JPasswordField getPasswordField1() {
        return passwordField1;
    }

    public JPasswordField getPasswordField2() {
        return passwordField2;
    }

    public JTextField getTextField1() {
        return textField1;
    }

    public JButton get注册Button() {
        return 注册Button;
    }

    public JPanel getRegister() {
        return Register;
    }

    private void $$$setupUI$$$() {
        Register = new JPanel(new BorderLayout());
        registerPenal = new JPanel();
        registerPenal.setLayout(new GridBagLayout());
        Register.add(registerPenal, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        注册TextField = new JTextField("注册");
        注册TextField.setHorizontalAlignment(JTextField.CENTER);
        注册TextField.setEditable(false);
        registerPenal.add(注册TextField, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 1; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        请输入您的账号和密码TextField = new JTextField("请输入您的账号和密码");
        请输入您的账号和密码TextField.setHorizontalAlignment(JTextField.CENTER);
        请输入您的账号和密码TextField.setEditable(false);
        registerPenal.add(请输入您的账号和密码TextField, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 2; c.insets = new Insets(8,8,8,8);
        registerPenal.add(new JLabel("账号"), c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 2; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        textField1 = new JTextField();
        registerPenal.add(textField1, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 3; c.insets = new Insets(8,8,8,8);
        registerPenal.add(new JLabel("密码"), c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 3; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        passwordField1 = new JPasswordField();
        registerPenal.add(passwordField1, c);

        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 4; c.insets = new Insets(8,8,8,8);
        registerPenal.add(new JLabel("确认密码"), c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 4; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(8,8,8,8);
        passwordField2 = new JPasswordField();
        registerPenal.add(passwordField2, c);

        c = new GridBagConstraints();
        c.gridx = 1; c.gridy = 5; c.insets = new Insets(8,8,8,8);
        注册Button = new JButton("注册");
        registerPenal.add(注册Button, c);
    }
}
