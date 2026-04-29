/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.userinter;

/**
 *
 * @author 25028983
 */
import javax.swing.*;
import javax.swing.JFrame;
public class UserInter {

    public static void main(String[] args) {
        
        JFrame frame = new JFrame();
        
       MyPane panel =new MyPane();
       frame.add(panel);
       
       frame.setSize(400,300);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setVisible(true);
        
    
        
       
        
        
    }
}
