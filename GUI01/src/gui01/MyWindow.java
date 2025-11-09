/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui01;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author shaun
 */
public class MyWindow extends JFrame implements ActionListener
{
    private JLabel Iblname,IblTest1,IblTest2,IBlFinal;
    private JTextField txtName, txtTest1,txtTest2,txtFinal;
    private JButton btnCalculator, btnClear, btnSave, btnRead;
    
    public MyWindow()
    {
        super();
        setTitle("MSA MARKS SYSTEM");
        setSize(300,300);
        setLayout (new GridLayout(6,3));
        createControls();
        setVisible(true);
    }
    
    public void createControls()
    {
        Iblname = new JLabel("Nmae");
        IblTest1 = new JLabel("Test 1");
        IblTest2 = new JLabel("Test 2");
        IBlFinal =  new JLabel ("Final");
        
        
        txtName = new JTextField();
        txtTest1 = new JTextField();
        txtTest2 = new JTextField();
        txtFinal = new JTextField();
        
        btnCalculator = new JButton("Calculator");
        btnCalculator.setMnemonic('c');
        btnCalculator.addActionListener(this);
            
        btnClear = new JButton("Clear");
        btnClear.setMnemonic('l');
        btnClear.addActionListener(this);
        
        
        btnSave = new JButton("Save");
        btnSave.setMnemonic('o');
        btnSave.addActionListener(this);
        
        btnRead = new JButton("Read");
        
        
        add(Iblname);
        add(txtName);
        add(IblTest1);
        add(txtTest1);
        add(IblTest2);
        add(txtTest2);
        add(IBlFinal);
        add(txtFinal);
        add(btnCalculator);
        add(btnClear);
        add(btnSave);
        add(btnRead);
        
        
    }
    public void actionPerformed(ActionEvent e)
    {
        Object source = e.getSource();
        
        if (source == btnCalculator)
        {
            int t1 = Integer.parseInt(txtTest1.getText());
            int t2 = Integer.parseInt(txtTest2.getText());
            
            double ans = (t1 + t2)/2;
            
            txtFinal.setText(""+ ans);
            
            
        }
        else if (source == btnClear)
            {
                ClearAll();
                
            }
        else if (source == btnSave)
        {
            File file = new File("student.txt");
            try
            {
                FileWriter fw = new FileWriter(file,true);
                BufferedWriter bw = new BufferedWriter(fw);
                
                bw.write(txtName.getText()+" "+txtTest1.getText()+" "+txtTest2.getText() +""+txtFinal.getText());
                
                bw.newLine();
                bw.close();
                fw.close();
                ClearAll();
                
                
            }
            catch(IOException err)
            {
                System.out.print(err.getMessage());
            }
      }
    }
    public void ClearAll()
    {
                txtName.setText(null);
                txtTest1.setText(null);
                txtTest2.setText(null);
                txtFinal.setText(null);
    }
}
