package View;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class HomeScreen {
    public static void main(String[] args) {
        JFrame frame=new JFrame();
        JButton allianceButton=new JButton();
        JButton contestButton=new JButton();
        JButton logButton=new JButton();
        JButton watchButton=new JButton();
        JButton UserInformation=new JButton();
        JPanel alliancePanel=new JPanel();
        frame.getContentPane().add(alliancePanel);
        JPanel contestPanel=new JPanel();
        frame.getContentPane().add(contestPanel);
        JPanel logPanel=new JPanel();
        frame.getContentPane().add(logPanel);
        JPanel watchPanel=new JPanel();
        frame.getContentPane().add(watchPanel);
        JPanel UserInformationPanel=new JPanel();
        frame.getContentPane().add(UserInformationPanel);
        JLabel AD1Label=new JLabel();
        JLabel AD2Label=new JLabel();
        JPopupMenu alliancepopupMenu = new JPopupMenu();
        JPopupMenu contestpopupMenu = new JPopupMenu();
        JPopupMenu logpopupMenu = new JPopupMenu();
        JPopupMenu watchpopupMenu = new JPopupMenu();
        JPopupMenu userinformationpopuoMenu = new JPopupMenu();

        allianceButton.setText("聯盟");
        alliancePanel.add(allianceButton);
        allianceButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 32));
        
        contestButton.setText("比賽");
        contestPanel.add(contestButton);
        contestButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 32));

        logButton.setText("紀錄");
        logPanel.add(logButton);
        logButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 32));

        watchButton.setText("觀看");
        watchPanel.add(watchButton);
        watchButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 32));

        UserInformation.setText("User Name");
        UserInformation.setText("User ID");
        UserInformationPanel.add(UserInformation);
        UserInformation.setFont(new Font("Microsoft YaHei", Font.BOLD, 32));

        alliancepopupMenu.add(new JMenuItem("我的聯盟"));
        alliancepopupMenu.add(new JMenuItem("申請加入"));

        allianceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                alliancepopupMenu.show(allianceButton, 0, allianceButton.getHeight());
            }
        });

        contestpopupMenu.add(new JMenuItem("參加比賽"));

        contestButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                contestpopupMenu.show(contestButton, 0, contestButton.getHeight());
            }
        });

        logpopupMenu.add(new JMenuItem("比賽紀錄"));
        logpopupMenu.add(new JMenuItem("統計資料"));

        logButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logpopupMenu.show(logButton, 0, logButton.getHeight());
            }
        });

        watchpopupMenu.add(new JMenuItem("觀看賽事"));

        watchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                watchpopupMenu.show(watchButton, 0, watchButton.getHeight());
            }
        });

        userinformationpopuoMenu.add(new JMenuItem("查看詳細資料"));
        userinformationpopuoMenu.add(new JMenuItem("修改帳戶"));
        userinformationpopuoMenu.add(new JMenuItem("修改密碼"));
        userinformationpopuoMenu.add(new JMenuItem("登出"));

        UserInformation.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                userinformationpopuoMenu.show(UserInformation, 0, UserInformation.getHeight());
            }
        });

        AD1Label.setBackground(Color.WHITE);
        AD1Label.setText("廣告");
        AD1Label.setFont(new Font("Microsoft YaHei", Font.BOLD, 32));
        AD1Label.setPreferredSize(new Dimension(500, 800));

        AD2Label.setBackground(Color.WHITE);
        AD2Label.setText("廣告");
        AD2Label.setFont(new Font("Microsoft YaHei", Font.BOLD, 32));
        AD2Label.setPreferredSize(new Dimension(500, 800));

        frame.setTitle("Home Screen");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(350, 150, 1280, 720);
        frame.setResizable(false);
        frame.setLayout(new GridBagLayout());
        frame.getContentPane().setBackground(Color.lightGray);
        frame.setVisible(true);

        GridBagConstraints cAllianceButton = new GridBagConstraints();
        cAllianceButton.gridx = 1; 
        cAllianceButton.gridy = 0;
        cAllianceButton.weightx = 0;
        cAllianceButton.weighty = 0;
        frame.add(allianceButton,cAllianceButton);

        GridBagConstraints cContestButton = new GridBagConstraints();
        cContestButton.gridx = 2; 
        cContestButton.gridy = 0;
        cContestButton.weightx = 0;
        cContestButton.weighty = 0;
        frame.add(contestButton,cContestButton);

        GridBagConstraints cLogButton = new GridBagConstraints();
        cLogButton.gridx = 3; 
        cLogButton.gridy = 0;
        cLogButton.weightx = 0;
        cLogButton.weighty = 0;
        frame.add(logButton,cLogButton);

        GridBagConstraints cWatchButton = new GridBagConstraints();
        cWatchButton.gridx = 4; 
        cWatchButton.gridy = 0;
        cWatchButton.weightx = 0;
        cWatchButton.weighty = 0;
        frame.add(watchButton,cWatchButton);

        GridBagConstraints cAD1Label = new GridBagConstraints();
        cAD1Label.gridx = 0;
        cAD1Label.gridy = 0;
        cAD1Label.insets=new Insets(20,200,20,200);
        frame.add(AD1Label,cAD1Label); 
        
        GridBagConstraints cAD2Label = new GridBagConstraints();
        cAD2Label.gridx = 5;
        cAD2Label.gridy = 0;
        cAD2Label.insets=new Insets(20,200,20,200);
        frame.add(AD2Label,cAD2Label);

        GridBagConstraints cUserInformation = new GridBagConstraints();
        cUserInformation.gridx = 0;
        cUserInformation.gridy = 0;
        cUserInformation.insets = new Insets(0, 20, 500, 0);
        frame.add(UserInformationPanel, cUserInformation);
    }
}
