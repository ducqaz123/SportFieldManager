
package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class JFrame_Example {

    public static void main(String[] args) {
        JFrame JFrameExample = new JFrame("JFrame Example");
        JLabel user = new JLabel("Username");
        user.setBounds(20,40,100,20);
        JLabel pass = new JLabel("Password");
        pass.setBounds(20,70,100,20);
        JButton jbt = new JButton("Đăng nhập");
        jbt.setBounds(130, 100, 100, 30);
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        username.setBounds(130,40,100,20);
        password.setBounds(130,70,100,20);
        jbt.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
               String name = username.getText();
               String matkhau = String.valueOf(password.getPassword());
               if (name.equals("ducqaz_123") && matkhau.equals("duc12345")){
                    JOptionPane.showMessageDialog(JFrameExample,"Login Succesful !!!");
               } else {
                   JOptionPane.showMessageDialog(JFrameExample,"Login Failed !! ");
               }
            }
        });
        JFrameExample.add(jbt);
        JFrameExample.add(user);
        JFrameExample.add(pass);
        JFrameExample.add(username);
        JFrameExample.add(password);
        JFrameExample.setSize(300,200);
        JFrameExample.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JFrameExample.setLayout(null);
        JFrameExample.setLocationRelativeTo(null);
        JFrameExample.setVisible(true);
    }
}
