package View;

import java.awt.*;
import javax.swing.*;

public class LoginView {
    public static void main(String[] args) {
        JButton button=new JButton();
        JButton button2=new JButton();
        JButton Audiencebutton=new JButton();
        JLabel label1 = new JLabel();
        JLabel label2 = new JLabel();
        JTextField textField1 = new JTextField();
        JTextField textField2 = new JTextField();

        button.setText("註冊帳號");
        button.setBorder(null);
        button.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));

        button2.setText("登入");
        button2.setBorder(null);
        button2.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));

        Audiencebutton.setText("我是觀眾");
        Audiencebutton.setBorder(null);
        Audiencebutton.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));

        
        label1.setText("帳號：");
        label1.setVerticalAlignment(JLabel.CENTER);
        label1.setHorizontalAlignment(JLabel.CENTER);
        label1.setFont(new Font("Microsoft YaHei",Font.BOLD,20));

        label2.setText("密碼：");
        label2.setVerticalAlignment(JLabel.CENTER);
        label2.setHorizontalAlignment(JLabel.CENTER);
        label2.setFont(new Font("Microsoft YaHei",Font.BOLD,20));

        JFrame frame = new JFrame();
        frame.setTitle("Log in");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 500);
        frame.setLocation(600, 300);
        frame.setLayout(new GridBagLayout());
        frame.setVisible(true);

        // 設定 label1 的位置和大小
        GridBagConstraints c1 = new GridBagConstraints();
        c1.gridx = 0;
        c1.gridy = 1;
        c1.weightx = 0;
        c1.weighty = 0;
        c1.insets=new Insets(10, 10,10, 10);
        frame.add(label1, c1);

        // 設定 textField1 的位置和大小
        GridBagConstraints cTextField1 = new GridBagConstraints();
        cTextField1.gridx = 1; // 在label1的右邊
        cTextField1.gridy = 1;
        cTextField1.weightx = 0;
        cTextField1.weighty = 0;
        cTextField1.insets = new Insets(10, 10, 10, 10);
        textField1.setColumns(15);
        textField1.setFont(new Font("Microsoft YaHei",Font.BOLD,20));
        frame.add(textField1, cTextField1);

        // 設定 label2 的位置和大小
        GridBagConstraints c2 = new GridBagConstraints();
        c2.gridx = 0;
        c2.gridy = 2;
        c2.weightx = 0;
        c2.weighty = 0;
        c2.insets = new Insets(10, 10, 10, 10);
        frame.add(label2, c2);

        // 設定 textField2 的位置和大小
        GridBagConstraints cTextField2 = new GridBagConstraints();
        cTextField2.gridx = 1; // 在label2的右邊
        cTextField2.gridy = 2;
        cTextField2.weightx = 0;
        cTextField2.weighty = 0;
        cTextField2.insets = new Insets(10, 10, 10, 10);
        textField2.setColumns(15);
        textField2.setFont(new Font("Microsoft YaHei",Font.BOLD,20));
        frame.add(textField2, cTextField2);

         // 設定 cbutton 的位置和大小
        GridBagConstraints cbutton = new GridBagConstraints();
        cbutton.gridx = 1; 
        cbutton.gridy = 3;
        cbutton.weightx = 0;
        cbutton.weighty = 0;
        frame.add(button,cbutton);

        GridBagConstraints cbutton2 = new GridBagConstraints();
        cbutton2.gridx = 0; 
        cbutton2.gridy = 3;
        cbutton2.weightx = 0;
        cbutton2.weighty = 0;
        frame.add(button2,cbutton2);

        GridBagConstraints cAudiencebutton = new GridBagConstraints();
        cAudiencebutton.gridx = 2; 
        cAudiencebutton.gridy = 3;
        cAudiencebutton.weightx = 0;
        cAudiencebutton.weighty = 0;
        frame.add(Audiencebutton,cAudiencebutton);
    }
}
