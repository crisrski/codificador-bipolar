/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

/**
 *
 * @author criski
 */
public class PanelGrafico extends javax.swing.JPanel {
 
    private int[] bits;
    private String[] signos;
 
    public PanelGrafico(){
        setBackground(new Color(255, 239, 239));
        setPreferredSize(new Dimension(1000, 170));
    }
 
    public void AsignarSignos(int[] bits, String[] signos){
        this.bits = bits;
        this.signos = signos;
        repaint();
    }
 
    public void Limpiar(){
        bits = null;
        signos = null;
        repaint();
    }
 
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
 
        if(signos == null){
            return;
        }
 
        Graphics2D g2 = (Graphics2D) g;
 
        int margenIzq = 40;
        int margenDer = 20;
        int anchoBit = (getWidth() - margenIzq - margenDer) / signos.length;
 
        int yPositivo = 55;
        int yNegativo = getHeight() - 25;
        int yCero = (yPositivo + yNegativo) / 2;
 
        g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
 
        g2.setColor(Color.BLACK);
        g2.drawString("+", 15, yPositivo + 5);
        g2.drawString("0", 15, yCero + 5);
        g2.drawString("-", 15, yNegativo + 5);
 
        g2.setColor(Color.LIGHT_GRAY);
        for(int i = 0; i <= signos.length; i++){
            int x = margenIzq + i * anchoBit;
            g2.drawLine(x, 10, x, getHeight() - 10);
        }
 
        g2.setColor(Color.BLACK);
        for(int i = 0; i < bits.length; i++){
            int x = margenIzq + i * anchoBit;
            g2.drawString(String.valueOf(bits[i]), x + anchoBit / 2 - 4, 30);
        }
 
        g2.setColor(Color.GRAY);
        g2.drawLine(margenIzq, yCero, margenIzq + signos.length * anchoBit, yCero);
 
        g2.setColor(new Color(103, 53, 41));
        g2.setStroke(new BasicStroke(3));
 
        int yAnterior = yCero;
 
        for(int i = 0; i < signos.length; i++){
            int x = margenIzq + i * anchoBit;
            int y = yCero;
 
            switch(signos[i]){
                case "+":
                    y = yPositivo;
                    break;
                case "-":
                    y = yNegativo;
                    break;
            }
 
            g2.drawLine(x, yAnterior, x, y);
            g2.drawLine(x, y, x + anchoBit, y);
 
            yAnterior = y;
        }
    }
}
