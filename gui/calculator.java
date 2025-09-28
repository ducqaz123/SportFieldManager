
package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class calculator {
    public static void main(String[] args) {
        JFrame cals = new JFrame("CALCULATOR");
        JLabel nb1 = new JLabel("First number");
        JLabel nb2 = new JLabel("Second number");
        JLabel res = new JLabel("Result");
        JTextField number1 = new JTextField();
        JTextField number2 = new JTextField();
        JTextField ans = new JTextField();
        JButton clear = new JButton("CLEAR");
        JButton add = new JButton("ADD");
        JButton sub = new JButton("SUB");
        JButton mul = new JButton("MUL");
        JButton div = new JButton("DIV");
        clear.setBounds(35,150,100,20);
        add.setBounds(35,180,70,20);
        sub.setBounds(120,180,70,20);
        mul.setBounds(205,180,70,20);
        div.setBounds(290,180,70,20);
        number1.setBounds(200,20,130,30);
        number2.setBounds(200,60,130,30);
        ans.setBounds(200,100,130,30);
        nb1.setBounds(30,20,160,30);
        nb2.setBounds(30,60,160,30);
        res.setBounds(30,100,160,30);
        
        cals.add(nb1);
        cals.add(nb2);
        cals.add(res);
        
        cals.add(number1);
        cals.add(number2);
        cals.add(ans);
        
        cals.add(clear);
        cals.add(add);
        cals.add(sub);
        cals.add(mul);
        cals.add(div);
        
        clear.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                number1.setText("");
                number2.setText("");
                ans.setText("");
            }
        });
        add.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                int a = Integer.parseInt(number1.getText()); 
                int b = Integer.parseInt(number2.getText()); 
                int tong = a + b;
               ans.setText(tong + "");
            }
        });
        sub.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
               int a = Integer.parseInt(number1.getText()); 
                int b = Integer.parseInt(number2.getText()); 
                int hieu = a - b;
               ans.setText(hieu + "");
            } 
        });
        mul.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
               int a = Integer.parseInt(number1.getText()); 
                int b = Integer.parseInt(number2.getText()); 
                int tich = a * b;
               ans.setText(tich + "");
            }
        });
        div.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                int a = Integer.parseInt(number1.getText()); 
                int b = Integer.parseInt(number2.getText()); 
                int thuong = a / b;
               ans.setText(thuong + "");
            } 
        });
        cals.setSize(400,300);
        cals.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cals.setLayout(null);
        cals.setLocationRelativeTo(null);
        cals.setVisible(true);
    }
}
