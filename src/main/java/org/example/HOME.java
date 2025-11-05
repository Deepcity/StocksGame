package org.example;

import org.example.pojo.GameData;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class HOME {

    private JPanel HOME;
    private JPanel mainWin;
    private JPanel info;
    private JTextPane textPane2;
    private JPanel controlList;
    private JButton 银行Button;
    private JButton 股市Button;
    private JButton 财产配置Button;
    private JButton 搬砖赚钱Button;
    private JButton 设置Button;
    private JTextPane textPane1;

    private JPanel bankPanel;
    private JButton 澳门Button;
    private JPanel stockPanel;
    private JPanel casinoPanel;
    private JPanel propertyPanel;
    private JPanel brickPanel;
    private CardLayout cardLayout;

    // 声明一个定时器
    private Timer timer;

    // 声明一个初始时间
    private long startTime;

    public JPanel getHOME() {
        return HOME;
    }

    public HOME(GameData user) {
        if (HOME == null) $$$setupUI$$$();
        cardLayout = new CardLayout();
        mainWin.setLayout(cardLayout);
        cardLayout.show(mainWin, "bankPanel");

        cardLayout.addLayoutComponent(bankPanel,"Bank");
        cardLayout.addLayoutComponent(brickPanel,"Brick");
        cardLayout.addLayoutComponent(stockPanel, "Stock");
        cardLayout.addLayoutComponent(casinoPanel, "Casino");
        cardLayout.addLayoutComponent(propertyPanel, "Property");

        银行Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainWin, "Bank");
            }
        });
        股市Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainWin, "Stock");
            }
        });
        财产配置Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainWin, "Property");
            }
        });
        搬砖赚钱Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainWin, "Brick");
            }
        });
        澳门Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainWin, "Casino");
            }
        });


        textPane1.setFont(new Font("微软雅黑", Font.PLAIN, 12));

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 获取并格式化当前时间和日期
                Date now = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String time = sdf.format(now);

                time += "\t";

                try {
                    setText(textPane1, time, 20, StyleConstants.ALIGN_CENTER);
                } catch (BadLocationException badLocationException) {
                    badLocationException.printStackTrace();
                }

                long currentTime = System.currentTimeMillis();
                long runTime = currentTime - startTime;
                int hours = (int) (runTime / 3600000);
                int minutes = (int) ((runTime % 3600000) / 60000);
                int seconds = (int) ((runTime % 60000) / 1000);
                String runTimeStr = String.format("运行时间：%02d:%02d:%02d", hours, minutes, seconds);

                try {
                    append(textPane1, runTimeStr, Color.BLACK, "微软雅黑");
                } catch (BadLocationException badLocationException) {
                    badLocationException.printStackTrace();
                }

                // 设置textPane1的光标位置为文档的末尾
                textPane1.setCaretPosition(textPane1.getDocument().getLength());
            }
        });

        // 启动定时器
        timer.start();

        // 记录初始时间
        startTime = System.currentTimeMillis();
        设置Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Setting");
                frame.setResizable(false);
                frame.setContentPane(new Setting().getPanel1());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            }
        });
    }

    public void setText(JTextPane textPane, String text, int size, int align) throws BadLocationException {
        StyledDocument doc = textPane.getStyledDocument();

        SimpleAttributeSet attr = new SimpleAttributeSet();
        StyleConstants.setFontSize(attr, size);
        StyleConstants.setAlignment(attr, align);

        textPane.setText(text);
        textPane.setCharacterAttributes(attr, false);

        doc.setParagraphAttributes(0, doc.getLength(), attr, false);
    }

    public void append(JTextPane textPane, String text, Color color, String font) throws BadLocationException {
        StyledDocument doc = textPane.getStyledDocument();

        SimpleAttributeSet attr = new SimpleAttributeSet();
        StyleConstants.setForeground(attr, color);
        StyleConstants.setFontFamily(attr, font);

        doc.insertString(doc.getLength(), text, attr);
    }

    private void $$$setupUI$$$() {
        HOME = new JPanel(new BorderLayout());
        controlList = new JPanel(new FlowLayout(FlowLayout.LEFT));
        HOME.add(controlList, BorderLayout.NORTH);

        银行Button = new JButton("银行");
        股市Button = new JButton("股市");
        财产配置Button = new JButton("财产配置");
        搬砖赚钱Button = new JButton("搬砖赚钱");
        澳门Button = new JButton("澳门");
        设置Button = new JButton("设置");
        controlList.add(银行Button);
        controlList.add(股市Button);
        controlList.add(财产配置Button);
        controlList.add(搬砖赚钱Button);
        controlList.add(澳门Button);
        controlList.add(设置Button);

        mainWin = new JPanel();
        HOME.add(mainWin, BorderLayout.CENTER);
        bankPanel = new JPanel();
        stockPanel = new JPanel();
        casinoPanel = new JPanel();
        propertyPanel = new JPanel();
        brickPanel = new JPanel();

        info = new JPanel(new BorderLayout());
        textPane2 = new JTextPane();
        info.add(textPane2, BorderLayout.CENTER);
        HOME.add(info, BorderLayout.WEST);

        textPane1 = new JTextPane();
        HOME.add(textPane1, BorderLayout.SOUTH);
    }
}
