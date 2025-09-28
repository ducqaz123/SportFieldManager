/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Extends;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author hoang
 */
public class Caculator extends JFrame{
    private JLabel  lblFirst,lblSecond,lblResult;
    private JTextField txtFirst,txtSecond,txtResult;
    private JButton btnClear,btnAdd,btnSub,btnMul,btnDiv;
    
    public Caculator (String title){
     this.setTitle(title);
     lblFirst =  new JLabel("First Number");
     lblSecond = new JLabel("Second Number");
     lblResult = new JLabel("Result");
     lblFirst.setBounds(50,30,130,30);
     lblSecond.setBounds(50,70,130,30);
     lblResult.setBounds(50,110,130,30);
     
     txtFirst = new JTextField();
     txtSecond = new JTextField();
     txtResult = new JTextField();
     txtFirst.setBounds(180,30,130,30);
     txtSecond.setBounds(180,70,130,30);
     txtResult.setBounds(180,110,130,30);
     
     btnClear = new JButton("CLEAR");
     btnAdd = new JButton("ADD");
     btnSub = new JButton("SUB");
     btnMul = new JButton("MUL");
     btnDiv = new JButton("DIV");
     btnClear.setBounds(55,150,100,20);
     btnAdd.setBounds(55,180,70,20);
     btnSub.setBounds(135,180,70,20);
     btnMul.setBounds(215,180,70,20);
     btnDiv.setBounds(295,180,70,20);

     
     this.add(lblFirst);
     this.add(lblSecond);
     this.add(lblResult);
     this.add(txtFirst);
     this.add(txtSecond);
     this.add(txtResult);
     this.add(btnClear);
     this.add(btnAdd);
     this.add(btnSub);
     this.add(btnMul);
     this.add(btnDiv);
     
     this.setSize(450,400);
     this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     this.setLocationRelativeTo(null);
     this.setLayout(null);
}
}
