package View;

import java.awt.*;
import javax.swing.*;

public class SigninView {
    public static void main(String[] args) {
        JButton Signinbutton=new JButton();
        JLabel Namelabel = new JLabel();
        JLabel Accountlabel = new JLabel();
        JLabel Passwordlabel = new JLabel();
        JTextField NametextField = new JTextField();
        JTextField AccounttextField = new JTextField();
        JTextField PasswordtextField = new JTextField();

        Signinbutton.setText("註冊");
        Signinbutton.setBorder(null);
        Signinbutton.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));
        
        Namelabel.setText("使用者名稱：");
        Namelabel.setVerticalAlignment(JLabel.CENTER);
        Namelabel.setHorizontalAlignment(JLabel.CENTER);
        Namelabel.setFont(new Font("Microsoft YaHei",Font.BOLD,20));

        Accountlabel.setText("帳號(電話號碼)：");
        Accountlabel.setVerticalAlignment(JLabel.CENTER);
        Accountlabel.setHorizontalAlignment(JLabel.CENTER);
        Accountlabel.setFont(new Font("Microsoft YaHei",Font.BOLD,20));

        Passwordlabel.setText("密碼：");
        Passwordlabel.setVerticalAlignment(JLabel.CENTER);
        Passwordlabel.setHorizontalAlignment(JLabel.CENTER);
        Passwordlabel.setFont(new Font("Microsoft YaHei",Font.BOLD,20));

        JFrame frame = new JFrame();
        frame.setTitle("Sign in");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 500);
        frame.setLocation(600, 300);
        frame.setLayout(new GridBagLayout());
        frame.setVisible(true);

        // 設定 label1 的位置和大小
        GridBagConstraints c1 = new GridBagConstraints();
        c1.gridx = 0;
        c1.gridy = 0;
        c1.weightx = 0;
        c1.weighty = 0;
        c1.insets=new Insets(10, 10,10, 10);
        frame.add(Namelabel, c1);

        // 設定 textField1 的位置和大小
        GridBagConstraints cNameTextField = new GridBagConstraints();
        cNameTextField.gridx = 1; // 在label1的右邊
        cNameTextField.gridy = 0;
        cNameTextField.weightx = 0;
        cNameTextField.weighty = 0;
        cNameTextField.insets = new Insets(10, 10, 10, 10);
        NametextField.setColumns(15);
        NametextField.setFont(new Font("Microsoft YaHei",Font.BOLD,20));
        frame.add(NametextField, cNameTextField);

        // 設定 label2 的位置和大小
        GridBagConstraints c2 = new GridBagConstraints();
        c2.gridx = 0;
        c2.gridy = 1;
        c2.weightx = 0;
        c2.weighty = 0;
        c2.insets = new Insets(10, 10, 10, 10);
        frame.add(Accountlabel, c2);

        // 設定 textField2 的位置和大小
        GridBagConstraints cAccountTextField = new GridBagConstraints();
        cAccountTextField.gridx = 1; // 在label2的右邊
        cAccountTextField.gridy = 1;
        cAccountTextField.weightx = 0;
        cAccountTextField.weighty = 0;
        cAccountTextField.insets = new Insets(10, 10, 10, 10);
        AccounttextField.setColumns(15);
        AccounttextField.setFont(new Font("Microsoft YaHei",Font.BOLD,20));
        frame.add(AccounttextField, cAccountTextField);

        GridBagConstraints c3 = new GridBagConstraints();
        c3.gridx = 0;
        c3.gridy = 2;
        c3.weightx = 0;
        c3.weighty = 0;
        c3.insets = new Insets(10, 10, 10, 10);
        frame.add(Passwordlabel, c3);

        GridBagConstraints cPasswordTextField = new GridBagConstraints();
        cPasswordTextField.gridx = 1;
        cPasswordTextField.gridy = 2;
        cPasswordTextField.weightx = 0;
        cPasswordTextField.weighty = 0;
        cPasswordTextField.insets = new Insets(10, 10, 10, 10);
        PasswordtextField.setColumns(15);
        PasswordtextField.setFont(new Font("Microsoft YaHei",Font.BOLD,20));
        frame.add(PasswordtextField, cPasswordTextField);

         // 設定 cbutton 的位置和大小
        GridBagConstraints cbutton = new GridBagConstraints();
        cbutton.gridx = 1; 
        cbutton.gridy = 3;
        cbutton.weightx = 0;
        cbutton.weighty = 0;
        frame.add(Signinbutton,cbutton);
    }
}
