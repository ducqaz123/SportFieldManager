
package gui;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class Gridlayout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Chess");
        frame.setLayout(new GridLayout(8,8));
        JButton[] txt = new JButton[64];

        for (int i = 0;i < 64;i++){
            txt[i] = new JButton();
            frame.add(txt[i]);
        }
        for (int i = 0;i < 8;i++){
            for (int j = 0;j < 8;j++){
                if ((i + j) % 2 == 0){
                    txt[i*8+j].setBackground(Color.BLACK);
                } else {
                    txt[i*8+j].setBackground(Color.WHITE);
                }
            }
        }
        
        frame.setSize(500,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
