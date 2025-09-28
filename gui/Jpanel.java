/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;



public class Jpanel {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Example");
        JButton btn1 = new JButton("NORTH");
        JButton btn2 = new JButton("SOUTH");
        JButton btn3 = new JButton("CENTER");
        JButton btn4 = new JButton("EAST");
        JButton btn5 = new JButton("WEST");
         
        frame.setLayout(new BorderLayout());
        frame.add(btn1,BorderLayout.NORTH);
        frame.add(btn2,BorderLayout.SOUTH);
        frame.add(btn3,BorderLayout.CENTER);
        frame.add(btn4,BorderLayout.EAST);
        frame.add(btn5,BorderLayout.WEST);
        
        frame.setSize(500,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
