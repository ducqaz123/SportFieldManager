
package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class ChuanHoa {
    public static void main(String[] args) {
        JFrame convert = new JFrame("Name Converter");
        JLabel fullname = new JLabel("Full Name");
        JLabel result = new JLabel("Result");
        JTextField name = new JTextField();
        JTextField ans = new JTextField();
        JButton convertName = new JButton("Convert");
        convertName.setBounds(140,115,90,30);
        name.setBounds(140,50,150,20);
        ans.setBounds(140,80,150,20);
        fullname.setBounds(30,50,100,20);
        result.setBounds(30,80,100,20);
        convert.add(convertName);
        convert.add(name);
        convert.add(ans);
        convert.add(fullname);
        convert.add(result);
        convertName.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String tmp = name.getText().toLowerCase();
                String[] a = tmp.split("\\s+");
                String token = "";
                for (String x : a){
                    token += Character.toUpperCase(x.charAt(0));
                    for (int i = 1;i < x.length();i++){
                        token += x.charAt(i);
                }
                    token += " ";
            }
            ans.setText(token.trim());
            }
        });
        convert.setSize(400,250);
        convert.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        convert.setLayout(null);
        convert.setLocationRelativeTo(null);
        convert.setVisible(true);
    }
}
