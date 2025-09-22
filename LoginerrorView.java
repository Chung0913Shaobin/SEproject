package View;

import java.awt.*;
import javax.swing.*;

public class LoginerrorView {
    public static void main(String[] args) {

        JButton button=new JButton();
        button.setBounds(110,120,60,25);
        button.setText("確定"); 

        JLabel label=new JLabel();
        label.setText("帳號密碼輸入錯誤!");
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.CENTER);
        label.setForeground(new Color(255, 0, 0));
        label.setFont(new Font("Microsoft YaHei",Font.BOLD,16));
        label.setVerticalAlignment(JLabel.CENTER);
        label.setHorizontalAlignment(JLabel.CENTER);

        JFrame frame=new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300,200);
        frame.setResizable(false);
        frame.setTitle("Login Error");
        frame.setLocation(820, 450);
        frame.setVisible(true);
        frame.add(button);
        frame.add(label);
        
        ImageIcon icon=new ImageIcon("View/error.png");
        frame.setIconImage(icon.getImage());
    }
}
