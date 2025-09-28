/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class Table {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Danh Sach Sinh Vien");
        Object[][] row = {
            {"SV001","Hoang Minh Duc","TPM3",3.6},
            {"SV002","Le Minh Hieu","TPM4",3.7},
            {"SV003","Nguyen Tran Anh Do","TPM3",4.0},
            {"SV005","Vuong Khanh Trinh","TPM6",3.5},
            {"SV004","Nguyen Thanh Phuc","TPM3",3.3},
            {"SV001","Hoang Minh Duc","TPM3",3.6},
            {"SV002","Le Minh Hieu","TPM4",3.7},
            {"SV003","Nguyen Tran Anh Do","TPM3",4.0},
            {"SV005","Vuong Khanh Trinh","TPM6",3.5},
            {"SV004","Nguyen Thanh Phuc","TPM3",3.3},
            {"SV001","Hoang Minh Duc","TPM3",3.6},
            {"SV002","Le Minh Hieu","TPM4",3.7},
            {"SV003","Nguyen Tran Anh Do","TPM3",4.0},
            {"SV005","Vuong Khanh Trinh","TPM6",3.5},
            {"SV004","Nguyen Thanh Phuc","TPM3",3.3},
            {"SV001","Hoang Minh Duc","TPM3",3.6},
            {"SV002","Le Minh Hieu","TPM4",3.7},
            {"SV003","Nguyen Tran Anh Do","TPM3",4.0},
            {"SV005","Vuong Khanh Trinh","TPM6",3.5},
            {"SV004","Nguyen Thanh Phuc","TPM3",3.3}
        };
        Object[] col = {"ID","Name","Class","GPA"};
        JTable tb = new JTable(row,col);
        JScrollPane scr = new JScrollPane(tb);
        frame.add(scr);
        frame.setSize(700,550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        //frame.setLayout(null);
        frame.setVisible(true);
    }
}
